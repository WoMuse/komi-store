// [INPUT]: 依赖翻译客户端、TweaksRepository、LocalizationManager、CacheManager 与 logger
// [OUTPUT]: 实现 DescriptionTranslationRepository；用 Google 或 Microsoft 翻译默认简介
// [POS]: 在 core/data/repository 承担简介翻译与缓存；详情页与列表卡片共用
// [PROTOCOL]: Update this header on change, then check AGENTS.md

package zed.rainxch.core.data.repository

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.first
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import zed.rainxch.core.data.cache.CacheManager
import zed.rainxch.core.data.cache.CacheManager.CacheTtl.REPO_DETAILS
import zed.rainxch.core.data.network.TranslationClientProvider
import zed.rainxch.core.data.services.LocalizationManager
import zed.rainxch.core.data.translation.GoogleTranslator
import zed.rainxch.core.data.translation.MicrosoftTranslator
import zed.rainxch.core.data.translation.Translator
import zed.rainxch.core.domain.logging.KomiStoreLogger
import zed.rainxch.core.domain.model.settings.TranslationProvider
import zed.rainxch.core.domain.repository.DescriptionTranslationRepository
import zed.rainxch.core.domain.repository.TweaksRepository
import zed.rainxch.core.domain.utils.ReadmeLanguageResolver
import java.io.IOException

class DescriptionTranslationRepositoryImpl(
    private val translationClientProvider: TranslationClientProvider,
    private val tweaksRepository: TweaksRepository,
    private val localizationManager: LocalizationManager,
    private val cacheManager: CacheManager,
    private val logger: KomiStoreLogger,
) : DescriptionTranslationRepository {
    @Serializable
    private data class CachedTranslation(
        val text: String?,
    )

    private val json =
        Json {
            ignoreUnknownKeys = true
            isLenient = true
        }

    private val googleTranslator =
        GoogleTranslator(httpClient = { translationClientProvider.client }, json = json)

    override suspend fun translatedDescription(text: String): String? {
        val appTag = tweaksRepository.getAppLanguage().first()
        val sourceTag = appTag?.takeIf { it.isNotBlank() } ?: localizationManager.getCurrentLanguageCode()
        val target = ReadmeLanguageResolver.canonicalTag(sourceTag) ?: sourceTag
        return text
            .takeIf { it.isNotBlank() && !target.equals("en", ignoreCase = true) }
            ?.let { resolveCachedTranslation(it, target) }
    }

    private suspend fun resolveCachedTranslation(
        text: String,
        target: String,
    ): String? {
        val provider = tweaksRepository.getTranslationProvider().first()
        val key = "description:translate:v2:$provider:$target:${text.length}:${text.hashCode()}"
        return cacheManager.get<CachedTranslation>(key)?.text ?: translateAndCache(text, target, provider, key)
    }

    @Suppress("TooGenericExceptionCaught")
    private suspend fun translateAndCache(
        text: String,
        target: String,
        provider: TranslationProvider,
        key: String,
    ): String? {
        var failed = false
        val translated =
            try {
                translate(text, target, provider)
            } catch (e: CancellationException) {
                throw e
            } catch (e: IOException) {
                failed = true
                logger.warn("Description translation failed for $target: ${e.message}")
                null
            } catch (e: RuntimeException) {
                failed = true
                logger.warn("Description translation failed for $target: ${e.message}")
                null
            }
        if (!failed) cacheManager.put(key, CachedTranslation(translated), REPO_DETAILS)
        return translated
    }

    private suspend fun translate(
        text: String,
        target: String,
        provider: TranslationProvider,
    ): String? {
        val translator = resolveTranslator(provider)
        val result = translator.translate(text, target, "auto")
        val detected = result.detectedSourceLanguage?.let(ReadmeLanguageResolver::canonicalTag)
        if (detected.equals(target, ignoreCase = true)) return null
        return result.translatedText.takeIf { it.isNotBlank() && it != text }
    }

    private suspend fun resolveTranslator(provider: TranslationProvider): Translator =
        if (provider == TranslationProvider.MICROSOFT) {
            val key = tweaksRepository.getMicrosoftTranslatorKey().first()
            val region = tweaksRepository.getMicrosoftTranslatorRegion().first()
            if (key.isNotBlank()) {
                MicrosoftTranslator(
                    httpClient = { translationClientProvider.client },
                    json = json,
                    subscriptionKey = key,
                    subscriptionRegion = region,
                )
            } else {
                googleTranslator
            }
        } else {
            googleTranslator
        }
}

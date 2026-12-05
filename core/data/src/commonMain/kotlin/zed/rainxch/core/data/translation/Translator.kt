// [INPUT]: 依赖 core/domain 的 TranslationResult
// [OUTPUT]: 提供 Translator 接口与 TranslationProviderNotConfiguredException
// [POS]: 在 core/data/translation 统一翻译器契约；Google 与 Microsoft 实现它
// [PROTOCOL]: Update this header on change, then check AGENTS.md

package zed.rainxch.core.data.translation

import zed.rainxch.core.domain.model.translation.TranslationResult

interface Translator {
    suspend fun translate(
        text: String,
        targetLanguage: String,
        sourceLanguage: String,
    ): TranslationResult

    val maxChunkSize: Int
}

class TranslationProviderNotConfiguredException(
    message: String,
) : RuntimeException(message)

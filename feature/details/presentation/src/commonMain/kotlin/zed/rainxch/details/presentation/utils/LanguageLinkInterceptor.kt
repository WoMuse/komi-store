// [INPUT]: 依赖 LocalUriHandler、core/domain 的 ReadmeLanguageResolver 与 SupportedLanguages
// [OUTPUT]: 提供 ProvideLanguageLinkInterceptor 可组合函数
// [POS]: 在 details presentation/utils 拦截 README 语言链接；由 About 与 MarkdownViewer 调用
// [PROTOCOL]: Update this header on change, then check AGENTS.md

package zed.rainxch.details.presentation.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.UriHandler
import zed.rainxch.core.domain.utils.ReadmeLanguageResolver
import zed.rainxch.details.presentation.model.SupportedLanguages

private const val INTERNAL_MARKDOWN_PATTERN =
    """(?i)^https://(?:raw\.githubusercontent\.com|github\.com)/[^/]+/[^/]+/(?:blob/)?[^/]+/.+\.(?:md|markdown)(?:[#?].*)?$"""

@Composable
fun ProvideLanguageLinkInterceptor(
    onTranslate: (String) -> Unit,
    onSelectReadmeLanguage: ((String) -> Unit)? = null,
    onClearTranslation: (() -> Unit)? = null,
    onOpenInternalMarkdown: ((String) -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    val defaultUriHandler = LocalUriHandler.current
    val customUriHandler =
        remember(defaultUriHandler, onTranslate, onSelectReadmeLanguage, onClearTranslation, onOpenInternalMarkdown) {
            object : UriHandler {
                override fun openUri(uri: String) {
                    if (Regex("""(?i)README\.md(?:[#?].*)?$""").find(uri) != null) {
                        if (onClearTranslation != null) {
                            onClearTranslation.invoke()
                            return
                        }
                    }

                    val match =
                        Regex(
                            """(?i)README[-._ ]?([a-z]{2,3}(?:[-_][a-z]{2,4})?)\.(?:md|markdown)(?:[#?].*)?$""",
                        ).find(uri)
                    if (match != null) {
                        val rawTag = match.groupValues[1]
                        val canonical = ReadmeLanguageResolver.canonicalTag(rawTag)
                        if (canonical != null && onSelectReadmeLanguage != null) {
                            onSelectReadmeLanguage.invoke(canonical)
                            return
                        }
                        val matchedLanguage =
                            SupportedLanguages.all.firstOrNull { it.code.equals(canonical, ignoreCase = true) }
                        if (matchedLanguage != null) {
                            onTranslate(matchedLanguage.code)
                            return
                        }
                    }

                    if (onOpenInternalMarkdown != null) {
                        val isInternalMarkdown = Regex(INTERNAL_MARKDOWN_PATTERN).find(uri) != null
                        if (isInternalMarkdown) {
                            onOpenInternalMarkdown.invoke(uri)
                            return
                        }
                    }

                    defaultUriHandler.openUri(uri)
                }
            }
        }
    CompositionLocalProvider(
        LocalUriHandler provides customUriHandler,
        content = content,
    )
}

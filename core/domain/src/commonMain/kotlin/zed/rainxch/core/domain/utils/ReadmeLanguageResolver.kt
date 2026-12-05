// [INPUT]: 只依赖 Kotlin 标准库；无模块依赖
// [OUTPUT]: 提供 canonicalTag、isChinese、normalizeFileName 与 selectPath
// [POS]: 在 core/domain/utils 承担语言标签归一化；data 与 presentation 共用
// [PROTOCOL]: Update this header on change, then check AGENTS.md

package zed.rainxch.core.domain.utils

object ReadmeLanguageResolver {
    private const val RANK_ROOT = 0
    private const val RANK_GITHUB = 1
    private const val RANK_DOCS = 2
    private const val RANK_DOC = 3
    private const val RANK_OTHER = 4

    private val tagAliases =
        mapOf(
            "cn" to "zh-CN",
            "zh" to "zh-CN",
            "zh-hans" to "zh-CN",
            "zh-cn" to "zh-CN",
            "hans" to "zh-CN",
            "tw" to "zh-TW",
            "hk" to "zh-TW",
            "zh-hant" to "zh-TW",
            "zh-tw" to "zh-TW",
            "hant" to "zh-TW",
            "jp" to "ja",
            "kr" to "ko",
            "br" to "pt-BR",
            "ua" to "uk",
            "in" to "id",
        )

    private val canonicalTags =
        setOf(
            "ar",
            "bn",
            "zh-CN",
            "zh-TW",
            "cs",
            "da",
            "nl",
            "en",
            "fi",
            "fr",
            "de",
            "el",
            "he",
            "hi",
            "hu",
            "id",
            "it",
            "ja",
            "ko",
            "ms",
            "no",
            "pl",
            "pt",
            "pt-BR",
            "ro",
            "ru",
            "es",
            "sv",
            "th",
            "tr",
            "uk",
            "uz",
            "vi",
        )

    fun canonicalTag(raw: String): String? {
        val key = raw.trim().lowercase().replace('_', '-')
        tagAliases[key]?.let { return it }
        return canonicalTags.firstOrNull { it.equals(key, ignoreCase = true) }
    }

    fun isChinese(raw: String?): Boolean = raw?.let { canonicalTag(it)?.startsWith("zh") } == true

    fun normalizeFileName(name: String): String {
        val base = name.substringAfterLast('/').lowercase()
        val withoutExtension = base.removeSuffix(".md").removeSuffix(".markdown")
        return buildString {
            withoutExtension.forEach { character ->
                when (character) {
                    '-', '_', '.', ' ' -> Unit
                    else -> append(character)
                }
            }
        }
    }

    fun selectPath(
        paths: List<String>,
        languageTag: String,
    ): String? {
        val tag = canonicalTag(languageTag) ?: return null
        val primary = tag.substringBefore('-').lowercase()

        val exact =
            buildSet {
                add("readme${compact(tag)}")
                tagAliases
                    .filterValues { it == tag }
                    .keys
                    .forEach { add("readme${compact(it)}") }
            }
        val byPrimary = "readme$primary"
        val defaults = setOf("readme", "readmemarkdown")

        val sorted = paths.sortedWith(compareBy(::directoryRank, { it.lowercase() }))
        return sorted.firstOrNull { normalizeFileName(it) in exact }
            ?: sorted.firstOrNull { normalizeFileName(it) == byPrimary }
            ?: sorted.firstOrNull { normalizeFileName(it) in defaults }
    }

    private fun compact(tag: String): String =
        buildString {
            tag.lowercase().forEach { character ->
                if (character != '-' && character != '_') append(character)
            }
        }

    private fun directoryRank(path: String): Int =
        when {
            '/' !in path -> RANK_ROOT
            path.startsWith(".github/") -> RANK_GITHUB
            path.startsWith("docs/") -> RANK_DOCS
            path.startsWith("doc/") -> RANK_DOC
            else -> RANK_OTHER
        }
}

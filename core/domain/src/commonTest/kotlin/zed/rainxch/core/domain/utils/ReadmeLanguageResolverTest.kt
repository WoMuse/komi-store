package zed.rainxch.core.domain.utils

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ReadmeLanguageResolverTest {
    @Test
    fun a_chinese_tag_matches_the_dotted_regional_filename() {
        val paths =
            listOf(
                "README.md",
                "README.zh-CN.md",
                ".github/README.zh_CN.md",
                "docs/README.zh-Hans.md",
            )

        val selected = ReadmeLanguageResolver.selectPath(paths, "zh-CN")

        assertEquals("README.zh-CN.md", selected)
    }

    @Test
    fun a_chinese_tag_matches_a_region_alias_filename() {
        val selected = ReadmeLanguageResolver.selectPath(listOf("README.md", "README.CN.md"), "zh-cn")

        assertEquals("README.CN.md", selected)
    }

    @Test
    fun a_short_tag_matches_a_hans_filename() {
        val selected = ReadmeLanguageResolver.selectPath(listOf("README.md", "README.zh-Hans.md"), "cn")

        assertEquals("README.zh-Hans.md", selected)
    }

    @Test
    fun a_directory_variant_matches_when_the_root_has_no_translation() {
        val paths = listOf("README.md", "docs/README.zh-CN.md")

        val selected = ReadmeLanguageResolver.selectPath(paths, "zh-CN")

        assertEquals("docs/README.zh-CN.md", selected)
    }

    @Test
    fun a_repo_without_a_translation_falls_back_to_the_default_readme() {
        val selected = ReadmeLanguageResolver.selectPath(listOf("README.md"), "zh-CN")

        assertEquals("README.md", selected)
    }

    @Test
    fun an_unknown_tag_selects_no_path() {
        val selected = ReadmeLanguageResolver.selectPath(listOf("README.md", "README.xx.md"), "xx")

        assertNull(selected)
    }

    @Test
    fun normalization_unifies_separators_and_extensions() {
        assertEquals("readmezhcn", ReadmeLanguageResolver.normalizeFileName("README.zh_CN.md"))
        assertEquals("readmezhhans", ReadmeLanguageResolver.normalizeFileName("docs/README.zh-Hans.markdown"))
    }

    @Test
    fun chinese_tags_are_detected_from_aliases() {
        assertTrue(ReadmeLanguageResolver.isChinese("zh-CN"))
        assertTrue(ReadmeLanguageResolver.isChinese("cn"))
        assertTrue(ReadmeLanguageResolver.isChinese("zh_Hans"))
        assertFalse(ReadmeLanguageResolver.isChinese("ja"))
        assertFalse(ReadmeLanguageResolver.isChinese("xx"))
    }
}

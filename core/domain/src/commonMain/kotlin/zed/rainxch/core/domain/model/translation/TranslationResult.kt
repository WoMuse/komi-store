// [INPUT]: 依赖 core/domain 模型；无框架依赖
// [OUTPUT]: 提供 TranslationResult 数据类
// [POS]: 在 core/domain/model/translation 承载译文与检测源语言；data 与 presentation 共用
// [PROTOCOL]: Update this header on change, then check AGENTS.md

package zed.rainxch.core.domain.model.translation

data class TranslationResult(
    val translatedText: String,
    val detectedSourceLanguage: String?,
)

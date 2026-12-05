// [INPUT]: 依赖 core/domain 模型；无框架依赖
// [OUTPUT]: 提供 translatedDescription；返回目标语言简介或 null
// [POS]: 在 core/domain/repository 定义简介翻译契约；core/data 实现，卡片 VM 消费
// [PROTOCOL]: Update this header on change, then check AGENTS.md

package zed.rainxch.core.domain.repository

interface DescriptionTranslationRepository {
    suspend fun translatedDescription(text: String): String?
}

// [INPUT]: 依赖 personality.model 的颜色、形状与动效模型
// [OUTPUT]: 提供 Personality 密封接口与 usesDecor 属性
// [POS]: 在 core.presentation 定义设计令牌；由 ClassicPersonality 与 MangaPersonality 实现
// [PROTOCOL]: Update this header on change, then check AGENTS.md
package zed.rainxch.core.presentation.personality

import zed.rainxch.core.presentation.personality.model.PersonalityColors
import zed.rainxch.core.presentation.personality.model.PersonalityDecor
import zed.rainxch.core.presentation.personality.model.PersonalityMotion
import zed.rainxch.core.presentation.personality.model.PersonalityShadow
import zed.rainxch.core.presentation.personality.model.PersonalityShape
import zed.rainxch.core.presentation.personality.model.PersonalityType

sealed interface Personality {
    val colors: PersonalityColors
    val type: PersonalityType
    val shape: PersonalityShape
    val shadow: PersonalityShadow
    val motion: PersonalityMotion
    val decor: PersonalityDecor get() = PersonalityDecor.None
}

val Personality.usesDecor: Boolean get() = decor != PersonalityDecor.None

// [INPUT]: 依赖 Compose 的 staticCompositionLocalOf；依赖 Personality 类型
// [OUTPUT]: 提供 LocalPersonality 组合局部量
// [POS]: 在 core.presentation 分发设计令牌；由 PersonalityTheme 提供值
// [PROTOCOL]: Update this header on change, then check AGENTS.md
package zed.rainxch.core.presentation.locals

import androidx.compose.runtime.staticCompositionLocalOf
import zed.rainxch.core.presentation.personality.Personality

val LocalPersonality =
    staticCompositionLocalOf<Personality> {
        error("No Personality provided. Wrap content in PersonalityTheme { }.")
    }

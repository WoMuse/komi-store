// [INPUT]: 依赖 kotlinx.serialization 的 Serializable
// [OUTPUT]: 提供 GitHub 树条目 DTO
// [POS]: 在 core/data/dto 承担路径与类型解码；供文件清单仓库使用
// [PROTOCOL]: Update this header on change, then check AGENTS.md

package zed.rainxch.core.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class GithubTreeEntry(
    val path: String,
    val type: String,
)

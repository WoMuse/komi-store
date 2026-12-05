// [INPUT]: 依赖 core/domain 模型；无框架依赖
// [OUTPUT]: 提供 ReadmeFileCatalog 接口与 readmePaths
// [POS]: 在 core/domain/repository 定义文件清单契约；core/data 实现
// [PROTOCOL]: Update this header on change, then check AGENTS.md

package zed.rainxch.core.domain.repository

interface ReadmeFileCatalog {
    suspend fun readmePaths(
        owner: String,
        repo: String,
        branch: String,
        sourceHost: String? = null,
    ): List<String>
}

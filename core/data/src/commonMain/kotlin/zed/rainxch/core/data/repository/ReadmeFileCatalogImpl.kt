// [INPUT]: 依赖 GitHubClientProvider、ForgejoClientRegistry、CacheManager 与 KomiStoreLogger
// [OUTPUT]: 实现 ReadmeFileCatalog；缓存 README 路径清单
// [POS]: 在 core/data/repository 抓取文件清单；README 加载与简介解析共用
// [PROTOCOL]: Update this header on change, then check AGENTS.md

package zed.rainxch.core.data.repository

import io.ktor.client.request.get
import zed.rainxch.core.data.cache.CacheManager
import zed.rainxch.core.data.cache.CacheManager.CacheTtl.README
import zed.rainxch.core.data.dto.GithubTreeResponse
import zed.rainxch.core.data.network.ForgejoClientRegistry
import zed.rainxch.core.data.network.GitHubClientProvider
import zed.rainxch.core.data.network.executeRequest
import zed.rainxch.core.domain.repository.ReadmeFileCatalog

class ReadmeFileCatalogImpl(
    private val clientProvider: GitHubClientProvider,
    private val forgejoClientRegistry: ForgejoClientRegistry,
    private val cacheManager: CacheManager,
) : ReadmeFileCatalog {
    override suspend fun readmePaths(
        owner: String,
        repo: String,
        branch: String,
        sourceHost: String?,
    ): List<String> {
        val key = "readme:paths:v1:${sourceHost ?: "github"}:$owner/$repo:$branch"
        cacheManager.get<List<String>>(key)?.let { return it }

        val paths =
            if (sourceHost == null) {
                githubPaths(owner, repo, branch)
            } else {
                forgejoPaths(owner, repo, branch, sourceHost)
            }

        cacheManager.put(key, paths, README)
        return paths
    }

    private suspend fun githubPaths(
        owner: String,
        repo: String,
        branch: String,
    ): List<String> {
        val response =
            clientProvider.client
                .executeRequest<GithubTreeResponse> {
                    get("https://api.github.com/repos/$owner/$repo/git/trees/$branch?recursive=1")
                }.getOrNull() ?: return emptyList()

        return response.tree
            .filter { it.type == "blob" && readmeName.matches(it.path.substringAfterLast('/')) }
            .map { it.path }
    }

    private suspend fun forgejoPaths(
        owner: String,
        repo: String,
        branch: String,
        sourceHost: String,
    ): List<String> {
        val client = forgejoClientRegistry.clientFor(sourceHost)
        val directories = listOf("", ".github", "docs", "doc")
        return buildList {
            directories.forEach { directory ->
                val entries =
                    if (directory.isEmpty()) {
                        client.listContentsRoot(owner, repo, branch).getOrNull()
                    } else {
                        client.listContents(owner, repo, directory, branch).getOrNull()
                    } ?: return@forEach

                entries
                    .filter { entry -> entry.path?.let { readmeName.matches(it.substringAfterLast('/')) } == true }
                    .forEach { entry -> add(entry.path ?: entry.name.orEmpty()) }
            }
        }.filter { it.isNotEmpty() }.distinct()
    }

    private companion object {
        val readmeName = Regex("""(?i)^readme([-._][a-z0-9_-]+)?\.(md|markdown)$""")
    }
}

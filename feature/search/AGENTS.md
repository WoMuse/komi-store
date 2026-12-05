# search/
> L2 | Parent: ../AGENTS.md

## 成员
`domain/`：搜索契约与筛选模型。
`SearchRepository.kt`：仓库搜索契约。
`SearchHistoryRepository.kt`：搜索历史契约。
`SearchSource.kt`：GitHub 与 Forgejo 来源。
`ProgrammingLanguage.kt`：语言筛选模型。
`ExploreResult.kt`：搜索结果模型。
`data/`：缓存、后端与直连实现。
`SearchRepositoryImpl.kt`：缓存、后端与 GitHub 回退。
`SearchHistoryRepositoryImpl.kt`：搜索历史本地存储。
`LruCache.kt`：页面缓存。
`SharedModule.kt`：Koin 模块装配。
`presentation/`：搜索、筛选与历史界面。
`SearchRoot.kt`：收集状态与事件。
`SearchViewModel.kt`：查询、筛选与可见性过滤；翻译前 20 个结果的默认简介。
`SearchState.kt`：屏幕状态。
`model/ParsedGithubLink.kt`：链接解析结果。
`utils/GithubUrlParser.kt`：剪贴板链接解析。
`components/SearchFiltersSheet.kt`：筛选面板。
`components/SearchHistorySection.kt`：历史区。
`mappers/SearchSourceMappers.kt`：来源映射为 UI 模型。

## 边界
domain 依赖 core/domain；data 再依赖 core/data。
presentation 依赖 core/presentation；平台类型来自 core/domain 的 DiscoveryPlatform。
入口为 GithubStoreGraph.SearchScreen(initialPlatform)。
结果来自 CacheManager、后端搜索与 GitHub 或 Forgejo 直连。
深度笔记见 CLAUDE.md。
[PROTOCOL]: Update this header on change, then check AGENTS.md

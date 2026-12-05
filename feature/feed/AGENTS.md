# feed/
> L2 | Parent: ../AGENTS.md

## 成员
`domain/`：分页应用流契约。
`FeedRepository.kt`：分页应用流查询契约。
`FeedPage.kt`：分页结果与离线标记。
`data/`：后端请求与缓存实现。
`FeedRepositoryImpl.kt`：后端请求、缓存与离线镜像。
`SharedModule.kt`：Koin 模块装配。
`presentation/`：Explore 卡片流界面。
`FeedRoot.kt`：收集状态与事件。
`FeedViewModel.kt`：分页加载与筛选；翻译前 20 个仓库的默认简介。
`FeedState.kt`：屏幕状态。
`FeedAction.kt`：动作密封接口。
`FeedEvent.kt`：导航一次性事件。
`model/FeedRepoCardMapper.kt`：后端实体映射为卡片。
`components/FeedPlatformBar.kt`：平台切换条，未启用。

## 边界
domain 依赖 core/domain；data 再依赖 core/data。
presentation 依赖 core/presentation；列表主体复用 DiscoveryFeed。
入口为 GithubStoreGraph.ExploreScreen；平台来自 BrowseFilterStore。
数据来自后端 /v1/feed、CacheManager 与离线镜像。
深度笔记见 CLAUDE.md。
[PROTOCOL]: Update this header on change, then check AGENTS.md

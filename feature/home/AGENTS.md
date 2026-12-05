# home/
> L2 | Parent: ../AGENTS.md

## 成员
`domain/`：榜单查询契约与分类模型。
`HomeRepository.kt`：榜单查询契约。
`HomeCategory.kt`：榜单分类枚举。
`TopicCategory.kt`：主题分类模型。
`data/`：榜单缓存与读取实现。
`HomeRepositoryImpl.kt`：榜单数据读取。
`CachedRepositoriesDataSource.kt`：后端与离线镜像读取。
`SharedModule.kt`：Koin 模块装配。
`dto/CachedRepoResponse.kt`：缓存响应实体。
`mappers/BackendToCachedMapper.kt`：后端实体转缓存实体。
`presentation/`：榜单与分类列表界面。
`HomeRoot.kt`：收集状态与事件。
`HomeViewModel.kt`：三个榜单分页与可见性过滤；翻译当前榜单前 20 个仓库的默认简介。
`HomeState.kt`：屏幕状态。
`model/ChartTab.kt`：榜单标签。
`model/HomeRepoCardUi.kt`：榜单卡片 UI 模型。
`components/RepositoryActionsSheet.kt`：卡片长按动作面板。
`categorylist/CategoryListRoot.kt`：分类列表页。

## 边界
domain 依赖 core/domain；data 再依赖 core/data。
presentation 依赖 core/presentation；列表主体复用 DiscoveryFeed。
入口为 GithubStoreGraph.ChartsScreen 与 CategoryListScreen。
数据来自后端分类列表、离线镜像与 CacheManager。
深度笔记见 CLAUDE.md。
[PROTOCOL]: Update this header on change, then check AGENTS.md

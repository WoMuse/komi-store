# recently-viewed/
> L2 | Parent: ../AGENTS.md

## 成员
`presentation/`：本地浏览历史。
`RecentlyViewedRoot.kt`：收集状态与事件。
`RecentlyViewedViewModel.kt`：历史读取与单条移除。
`RecentlyViewedState.kt`：屏幕状态。
`RecentlyViewedAction.kt`：动作密封接口。
`model/RecentlyViewedRepo.kt`：历史条目 UI 模型。
`mappers/RecentlyViewedRepoMapper.kt`：实体映射为 UI 模型。
`components/RecentlyViewedItem.kt`：历史条目。

## 边界
domain 与 data 模块没有源码；presentation 依赖 core/domain、core/presentation。
入口为 GithubStoreGraph.RecentlyViewedScreen。
数据来自 SeenReposRepository 的 Room 表，无网络读取。
Details 加载与卡片标为已看都会写入该表。
深度笔记见 CLAUDE.md。
[PROTOCOL]: Update this header on change, then check AGENTS.md

# starred/
> L2 | Parent: ../AGENTS.md

## 成员
`presentation/`：本地星标列表。
`StarredReposRoot.kt`：收集状态与事件。
`StarredReposViewModel.kt`：同步与搜索。
`StarredReposState.kt`：屏幕状态。
`StarredReposAction.kt`：动作密封接口。
`mappers/StarredRepoToUiMapper.kt`：实体映射为 UI 模型。
`model/StarredRepositoryUi.kt`：星标条目 UI 模型。
`model/StarredSortRule.kt`：星标排序规则。
`components/StarredRepositoryItem.kt`：星标条目。

## 边界
domain 与 data 模块没有源码；presentation 依赖 core/domain、core/presentation。
入口为 GithubStoreGraph.StarredReposScreen。
Room 为读取源；StarredRepository 按需同步 /user/starred。
心形按钮写入 FavouritesRepository；这里不取消星标。
深度笔记见 CLAUDE.md。
[PROTOCOL]: Update this header on change, then check AGENTS.md

# favourites/
> L2 | Parent: ../AGENTS.md

## 成员
`presentation/`：收藏列表与星标导入。
`FavouritesRoot.kt`：收集状态与事件。
`FavouritesViewModel.kt`：收藏列表与排序。
`FavouritesState.kt`：列表屏幕状态。
`FavouritesAction.kt`：列表动作密封接口。
`FavouriteRepositoryMapper.kt`：实体映射为 UI 模型。
`model/FavouriteRepository.kt`：收藏 UI 模型。
`model/FavouritesSortRule.kt`：收藏排序规则。
`components/FavouriteRepositoryItem.kt`：收藏条目。
`import/ImportStarsRoot.kt`：星标导入页。
`import/ImportStarsViewModel.kt`：候选筛选与批量收藏。
`import/ImportCandidateUi.kt`：导入候选 UI 模型。

## 边界
domain 与 data 模块没有源码；presentation 依赖 core/domain、core/presentation。
入口为 GithubStoreGraph.FavouritesScreen 与 ImportStarsScreen。
收藏数据来自 FavouritesRepository，落在 Room。
导入候选来自 StarredRepository.fetchStarredForUsername。
深度笔记见 CLAUDE.md。
[PROTOCOL]: Update this header on change, then check AGENTS.md

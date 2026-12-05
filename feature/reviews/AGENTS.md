# reviews/
> L2 | Parent: ../AGENTS.md

## 成员
`presentation/`：评论列表与撰写页。
`ReviewsRoot.kt`：收集状态与事件。
`ReviewsViewModel.kt`：分页、筛选与投票。
`ReviewsUiState.kt`：屏幕状态。
`ReviewsAction.kt`：动作密封接口。
`ReviewsEvent.kt`：导航一次性事件。
`components/ReviewSheets.kt`：撰写、举报与回复面板。
`components/ReviewsEmpty.kt`：空状态。
`moderation/ModerationRoot.kt`：审核队列页。
`moderation/ModerationViewModel.kt`：隐藏与删除操作。
`utils/ReviewErrorMessages.kt`：错误映射为字符串资源。

## 边界
domain 与 data 模块没有源码；presentation 依赖 core/domain、core/presentation。
ReviewsRepository 与模型来自 core/domain；后端调用在 core/data。
入口为 GithubStoreGraph.ReviewsScreen 与 ReviewModerationScreen。
Details 评分区打开列表；changes 通知 Details 重载。
深度笔记见 CLAUDE.md。
[PROTOCOL]: Update this header on change, then check AGENTS.md

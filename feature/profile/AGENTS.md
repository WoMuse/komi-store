# profile/
> L2 | Parent: ../AGENTS.md

## 成员
`presentation/`：账号入口与公告。
`ProfileRoot.kt`：收集状态与事件。
`ProfileViewModel.kt`：会话状态与入口展示。
`ProfileState.kt`：密封会话状态。
`ProfileAction.kt`：动作密封接口。
`ProfileEvent.kt`：导航一次性事件。
`components/ProfileSections.kt`：入口列表。
`components/LogoutDialog.kt`：退出确认对话框。
`announcements/AnnouncementsViewModel.kt`：公告与未读数。
`announcements/AnnouncementsScreen.kt`：无状态公告页。
`whatsnew/WhatsNewViewModel.kt`：更新条目与已读标记。
`whatsnew/WhatsNewHistoryScreen.kt`：无状态更新历史页。

## 边界
domain 与 data 模块没有源码；presentation 依赖 core/domain、core/presentation。
入口为 GithubStoreGraph.ProfileGraph，内含 ProfileScreen。
会话来自 UserSessionRepository.lastKnownSession。
公告与更新 VM 为应用级；未读数驱动 Profile 行与底栏。
深度笔记见 CLAUDE.md。
[PROTOCOL]: Update this header on change, then check AGENTS.md

# tweaks/
> L2 | Parent: ../AGENTS.md

## 成员
`presentation/`：设置、关于与子页面。
`TweaksRoot.kt`：收集状态与事件。
`TweaksViewModel.kt`：应用级设置读写。
`TweaksState.kt`：设置屏幕状态。
`TweaksAction.kt`：动作密封接口。
`TweaksEvent.kt`：一次性事件。
`RestartApp.kt`：重启应用 expect 声明。
`components/sections/TweaksSections.kt`：设置分区汇总。
`components/shell/SettingsRow.kt`：设置行基础组件。
`components/desktop/TweaksDesktopContent.kt`：桌面侧栏布局。
`appinfo/AppInfoRoot.kt`：关于页。
`licenses/LicensesRoot.kt`：许可证页。
`feedback/FeedbackViewModel.kt`：反馈草稿与发送。
`hidden/HiddenRepositoriesRoot.kt`：隐藏仓库列表。
`skipped/SkippedUpdatesRoot.kt`：跳过版本列表。
`hosttokens/HostTokensRoot.kt`：按主机令牌页。
`mirror/MirrorPickerRoot.kt`：镜像测速与选择。
`utils/TweaksDeepLinkBus.kt`：桌面帮助菜单桥接。
其余按同层模式组织。

## 边界
domain 与 data 模块没有源码；presentation 依赖 core/domain、core/data、core/presentation。
入口为 TweaksScreen、AboutScreen、LicensesScreen 与各设置子页面。
设置写入 TweaksRepository 与 HostTokenRepository。
平台差异经 expect/actual 与 Koin 注入；界面只持有设置值。
深度笔记见 CLAUDE.md。
[PROTOCOL]: Update this header on change, then check AGENTS.md

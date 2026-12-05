# apps/
> L2 | Parent: ../AGENTS.md

## 成员
`domain/`：应用列表契约与导入模型。
`AppsRepository.kt`：已安装应用与链接仓库契约。
`GithubRepoInfo.kt`：链接候选仓库信息。
`ImportFormat.kt`：备份导入格式。
`ImportResult.kt`：备份导入结果。
`data/`：仓储实现与 Koin 装配。
`AppsRepositoryImpl.kt`：Room 读写与仓库匹配。
`SharedModule.kt`：Koin 模块装配。
`presentation/`：Library 列表与导入向导。
`AppsRoot.kt`：收集状态与事件。
`AppsViewModel.kt`：更新检查与备份导入。
`AppsState.kt`：列表屏幕状态。
`AppsAction.kt`：列表动作密封接口。
`AppsEvent.kt`：导航与面板一次性事件。
`AppsDownloadMirror.kt`：下载镜像选择逻辑。
`VersionLine.kt`：版本行解析。
`components/LibraryRow.kt`：应用行通用布局。
`components/LibraryAppRow.kt`：已安装应用行。
`components/LibraryDownloadRow.kt`：下载任务行。
`components/LinkAppBottomSheet.kt`：应用与仓库链接面板。
`components/AdvancedAppSettingsBottomSheet.kt`：单应用高级设置。
`components/VariantPickerDialog.kt`：变体固定对话框。
`import/ExternalImportRoot.kt`：外部应用导入向导。
`import/ExternalImportViewModel.kt`：扫描与候选匹配。
`starred/StarredPickerRoot.kt`：星标仓库挑选页。
`starred/StarredPickerViewModel.kt`：星标仓库 APK 检查。
其余按同层模式组织。

## 边界
domain 依赖 core/domain；data 再依赖 core/data。
presentation 依赖 core/presentation；界面只持有 UI 模型。
入口为 GithubStoreGraph.AppsScreen、ExternalImportScreen、StarredPickerScreen。
Room 提供列表数据；跳转携带 sourceHost 进入 DetailsScreen。
深度笔记见 CLAUDE.md。
[PROTOCOL]: Update this header on change, then check AGENTS.md

# androidApp/
> L2 | Parent: ../AGENTS.md

## 成员
`MainActivity.kt`：Activity 入口；setContent 装载 App；接收深链。
`GithubStoreApp.kt`：Application 入口；initKoin 与后台任务装配。
`LocalNetworkHosts.kt`：本地主机集合；合并代理、forge 与翻译主机。
`SystemBarUtils.kt`：updateSystemBars；同步状态栏与导航栏外观。
`DisplayModePreference.kt`：applyDisplayModePreference；未知 id 回退默认。
`DiagnosticSession.kt`：诊断会话；追加日志头并构建分享包。
`AndroidDiagnosticSessionController.kt`：DiagnosticSessionController 实现。
`DiagnosticSessionModule.kt`：Koin 模块；绑定诊断控制器。
`KermitDiagnosticLogWriter.kt`：Kermit LogWriter；脱敏落盘并裁剪。
`AndroidManifest.xml`：清单；声明权限、Activity 与 provider。
`proguard-rules.pro`：R8 规则；保留序列化、导航与 AIDL 类。
`TargetSdk37TestBase.kt`：测试基类；target SDK 37 环境。
`PredictiveBackTest.kt`：预测返回手势测试。
`EdgeToEdgeInsetsTest.kt`：边到边 insets 测试。
`DetailsBackTest.kt`：详情页返回测试。
`ClassicPersonalityInsetsTest.kt`：Classic 个性 insets 测试。

## 边界
androidApp 依赖 composeApp 与 core。
AndroidManifest 声明权限、Activity 与 provider。
MainActivity 接收深链；DeepLinkParser 解析目标。
GithubStoreApp 装配 Koin 与后台任务。
应用壳让共享界面运行在 Android 平台。

[PROTOCOL]: Update this header on change, then check AGENTS.md

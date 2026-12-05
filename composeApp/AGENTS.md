# composeApp/
> L2 | Parent: ../AGENTS.md

## 成员
`Main.kt`：根 Composable App；装配 PersonalityTheme 与 AppNavigation；接收 deepLinkUri 与回调。
`MainViewModel.kt`：主 ViewModel；合并外观与会话流；onAction 关闭弹窗。
`MainState.kt`：主 UI 状态；持有外观、登录、限流与头像字段。
`MainAction.kt`：密封动作；关闭限流弹窗与会话过期弹窗。
`StartupPreferences.kt`：启动偏好超时常量；值为 2000 毫秒。
`HandleKeyboardEvents.kt`：Ctrl+F 事件消费；导航到 SearchScreen。
`HandleDesktopToolbarDeeplinks.kt`：深链 channel 消费；导航或发布事件到 DeepLinkBus。
`GithubStoreGraph.kt`：类型安全路由密封接口；@Serializable 目标与参数。
`AppNavigation.kt`：NavHost 装配；声明全部 composable 目标；含 SharedTransitionLayout。
`NavigationUtils.kt`：路由字符串解析；提供 bottomNavIndex 与 getCurrentScreen。
`ProfileGraph.kt`：个人主页子图；profileGraph 扩展函数。
`BottomNavigation.kt`：底部导航栏；KomiBottomBar 与 Classic 标签卡切换。
`BottomNavigationItem.kt`：导航项模型；标题资源、图标与目标路由。
`BottomNavigationUtils.kt`：导航项清单；allowedScreens 排除 SearchScreen。
`DesktopSidebar.kt`：桌面侧栏；浏览、平台与分类；注入 BrowseFilterStore。
`AdaptiveDetailPaneContent.kt`：自适应详情面板；Main、About、WhatsNew 内部路由。
`initKoin.kt`：Koin 启动入口；装配 main、core 与各 feature 模块。
`ViewModelsModule.kt`：ViewModel 装配；按参数构造 ViewModel 实例。
`SharedModules.kt`：mainModule；装配 MainViewModel。
`WhatsNewModule.kt`：WhatsNewLoader 单例；注入 WhatsNewLoaderImpl。
`DeepLinkParser.kt`：URI 解析；严格校验 owner 与 repo；extractSupportedUrl。
`DeepLinkDestination.kt`：深链目标密封接口；含仓库、Home、Apps 与认证目标。
`WhatsNewSheet.kt`：新功能弹层；KomiSheet 展示条目分段与按钮。
`WhatsNewLoaderImpl.kt`：WhatsNewLoader 实现；按语言回退读取 JSON。
`KnownWhatsNewVersionCodes.kt`：已知版本号列表；范围 23 至 15。
`SessionExpiredDialog.kt`：会话过期对话框；重新登录与访客入口。
`RateLimitDialog.kt`：限流对话框；重置分钟数与登录引导。
`KeyboardNavigation.kt`：键盘事件 Channel；events 只读流。
`KeyboardNavigationEvent.kt`：键盘事件密封接口；OnCtrlFClick。
`DesktopApp.kt`：桌面 main 入口；窗口、MenuBar、单实例与深链。
`DesktopDeepLink.kt`：桌面 scheme 注册；单实例 socket 转发。
`CrashReporter.kt`：桌面崩溃日志；session.log 与 crash dump。
`A11yCrashGuard.kt`：macOS 无障碍崩溃抑制。
`WindowStateStore.kt`：窗口状态持久化；window-state.json。
`WindowsDarkTitleBar.kt`：Windows 深色标题栏与 macOS 外观。

## 边界
composeApp 依赖 core 三层与各 feature 模块。
commonMain 定义 App、导航、DI 与深链解析。
Android 与桌面共用 App 与 NavHost。
jvmMain 提供窗口、崩溃日志与 scheme 注册。
共享入口让两端复用界面与状态编排。

[PROTOCOL]: Update this header on change, then check AGENTS.md

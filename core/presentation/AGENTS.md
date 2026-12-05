# presentation/
> L2 | Parent: ../AGENTS.md

## 成员
`presentation/`：头像规格；ProfileAvatarSpec；代表文件：`ProfileAvatarSpec.kt`。
`presentation/components/`：跨平台基础组件；GitHubStoreImage、InstalledAppIcon、ScrollbarContainer；代表文件：`GitHubStoreImage.kt`。
`presentation/components/adaptive/`：列表详情自适应布局；AdaptiveListDetail；代表文件：`AdaptiveListDetail.kt`。
`presentation/components/badge/`：徽标组件；KomiBadge、尺寸与色调；代表文件：`KomiBadge.kt`。
`presentation/components/bars/`：导航与顶栏组件；KomiTopBar、KomiBottomBar；代表文件：`KomiTopBar.kt`。
`presentation/components/buttons/`：按钮组件；KomiButton、图标按钮、分段控件；代表文件：`KomiButton.kt`。
`presentation/components/cards/`：仓库卡片组件；KomiRepoCard、DiscoveryRepoCard；简介优先取 translatedDescription 结果；代表文件：`KomiRepoCard.kt`。
`presentation/components/chips/`：芯片组件；KomiChip、KomiChipKind；代表文件：`KomiChip.kt`。
`presentation/components/discovery/`：发现流与平台筛选；DiscoveryFeed、DiscoveryPlatformFilter；代表文件：`DiscoveryFeed.kt`。
`presentation/components/dividers/`：分隔线组件；KomiDivider；代表文件：`KomiDivider.kt`。
`presentation/components/icon/`：图标组件；KomiIcon；代表文件：`KomiIcon.kt`。
`presentation/components/inputs/`：输入组件；文本框、开关、滑块、复选；代表文件：`KomiTextField.kt`。
`presentation/components/lists/`：列表组件；KomiList、KomiListItem；代表文件：`KomiList.kt`。
`presentation/components/markdown/`：Markdown 渲染；代码高亮、图片变换、警告块；代表文件：`GithubStoreMarkdownComponents.kt`。
`presentation/components/overlays/`：浮层组件；对话框、菜单、Toast、Sheet；代表文件：`KomiDialog.kt`。
`presentation/components/progress/`：进度组件；KomiProgress；代表文件：`KomiProgress.kt`。
`presentation/components/refresh/`：下拉刷新；KomiPullToRefresh、PullToRefreshSource；代表文件：`KomiPullToRefresh.kt`。
`presentation/components/reviews/`：评分与评论组件；ReviewCard、StarRating；代表文件：`ReviewCard.kt`。
`presentation/components/scaffold/`：页面骨架；KomiScaffold；代表文件：`KomiScaffold.kt`。
`presentation/components/shapes/`：自定义形状；MorphShape、SpeechBubbleShape；代表文件：`MorphShape.kt`。
`presentation/components/surfaces/`：表面与纸张质感；KomiSurface、KomiScreentone；代表文件：`KomiSurface.kt`。
`presentation/components/text/`：文本组件；KomiText、KomiHeadline、KomiTextRole；代表文件：`KomiText.kt`。
`presentation/composeResources/`：14 语言字符串；drawable、font 与 whatsnew 资源；代表文件：`values/strings.xml`。
`presentation/layout/`：布局参数；FormFactor、GridColumns、ScaffoldPadding；代表文件：`GridColumns.kt`。
`presentation/locals/`：CompositionLocal 集合；LocalPersonality、LocalStatusColors；代表文件：`LocalPersonality.kt`。
`presentation/model/`：UI 模型；GithubUserUi、GithubRepoSummaryUi；后者带 localizedDescription 字段，存翻译后的简介；代表文件：`GithubUserUi.kt`。
`presentation/personality/`：Personality sealed interface；Classic 与 Manga 实现；代表文件：`Personality.kt`。
`presentation/personality/classic/`：Classic 主题 token；色彩、字体、形状；代表文件：`ClassicColors.kt`。
`presentation/personality/fonts/`：字体资源；KomiFontFamily、KomiScript；代表文件：`KomiFontFamily.kt`。
`presentation/personality/manga/`：Manga 主题 token；纸张、强调色、装饰；代表文件：`MangaColors.kt`。
`presentation/personality/manga/decoration/`：漫画装饰绘制；网点纸、墨迹、速度线；代表文件：`GridPaper.kt`。
`presentation/personality/model/`：Personality 数据模型；颜色、形状、动效；代表文件：`PersonalityColors.kt`。
`presentation/personality/utils/`：主题辅助；PersonalityThemeProvider、PersonalityPreview；代表文件：`PersonalityThemeProvider.kt`。
`presentation/spacing/`：间距 token；Spacing；代表文件：`Spacing.kt`。
`presentation/status/`：状态色板；StatusColors、StatusPalette；代表文件：`StatusColors.kt`。
`presentation/testing/`：测试标签；KomiTestTags；代表文件：`KomiTestTags.kt`。
`presentation/utils/`：格式化与扩展；错误映射、时间、文件大小、事件观察；代表文件：`ErrorMessages.kt`。

## 边界
presentation 依赖 domain 与 Compose Multiplatform。
所有 presentation feature、androidApp、composeApp 依赖 presentation。
domain 模型经 utils mapper 转成 UI 模型；Komi 组件从 LocalPersonality 读取 token。
Res.string 提供 14 语言文本。
UI 不依赖 data；网络与存储由上层注入。

[PROTOCOL]: Update this header on change, then check AGENTS.md

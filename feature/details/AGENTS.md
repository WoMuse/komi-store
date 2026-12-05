# details/
> L2 | Parent: ../AGENTS.md

## 成员
`domain/`：详情、翻译与安装契约。
`DetailsRepository.kt`：仓库详情与发布数据契约；getReadme 按应用语言选文件，getReadmeForLanguage 按链接语言选文件。
`TranslationRepository.kt`：README 翻译契约。
`AttestationVerifier.kt`：APK 校验接口。
`InstallationManager.kt`：安装流程接口。
`VersionHelper.kt`：版本比较纯逻辑。
`ApkValidationResult.kt`：APK 校验结果。
`data/`：仓储、翻译与安装实现。
`DetailsRepositoryImpl.kt`：GitHub 与 Forgejo 数据读取。
`TranslationRepositoryImpl.kt`：翻译提供方调度。
`AttestationVerifierImpl.kt`：APK 校验实现。
`InstallationManagerImpl.kt`：安装路径实现。
`ReadmeLocalizationHelper.kt`：README 语言检测。
`utils/LanguageLinkInterceptor.kt`：语言链接拦截；优先加载原生 README，再翻译，最后开浏览器。
`preprocessMarkdown.kt`：HTML 表格转 Markdown 块。
`translation/Translator.kt`：翻译提供方接口。
`presentation/`：详情、发布与安装界面。
`DetailsRoot.kt`：收集状态与事件。
`DetailsViewModel.kt`：详情与安装状态编排。
`RawDetailsStateMapper.kt`：原始状态映射为 UI 状态。
`components/SmartInstallButton.kt`：安装与更新按钮。
`components/ReleaseAssetsPicker.kt`：多平台资产选择。
`components/AppHeader.kt`：仓库头部与平台切片。
`about/AboutRoot.kt`：完整 README 页面；语言请求先查原生文件，再回退翻译。
`whatsnew/WhatsNewRoot.kt`：发布说明页面。
`markdownviewer/MarkdownViewerScreen.kt`：Markdown 文档页。
其余按同层模式组织。

## 边界
domain 依赖 core/domain；data 再依赖 core/data。
presentation 依赖 core/presentation；UI 模型来自 RawDetailsStateMapper。
入口为 GithubStoreGraph.DetailsScreen。
数据来自后端、GitHub 与 Forgejo；更新状态回写 InstalledAppsRepository。
README 路径由 core/domain 的 ReadmeFileCatalog 一次列目录并缓存；不再逐个猜路径。
卡片与头部简介由 core/data 的 DescriptionTranslationRepository 翻译并缓存；原文仍是 repository.description。
深度笔记见 CLAUDE.md。
[PROTOCOL]: Update this header on change, then check AGENTS.md

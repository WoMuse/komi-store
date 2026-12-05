# domain/
> L2 | Parent: ../AGENTS.md

## 成员
`domain/`：expect/actual 平台入口；getPlatform、getOsVersion、getSystemLocaleTag；代表文件：`Platform.kt`。
`domain/diagnostics/`：诊断日志环形缓冲；脱敏与会话控制；代表文件：`DiagnosticLogRing.kt`。
`domain/helpers/`：平台能力接口；AppLauncher、BrowserHelper、ClipboardHelper、ShareManager；代表文件：`AppLauncher.kt`。
`domain/logging/`：日志接口；KomiStoreLogger；代表文件：`KomiStoreLogger.kt`。
`domain/model/account/`：账号与主机 token 模型；SessionSnapshot、UserProfile；代表文件：`HostToken.kt`。
`domain/model/account/github/`：GitHub 用户与 release 模型；设备流模型；代表文件：`GithubRelease.kt`。
`domain/model/announcement/`：公告与 What's New 模型；代表文件：`Announcement.kt`。
`domain/model/apk/`：APK 检查模型；权限与包信息；代表文件：`ApkInspection.kt`。
`domain/model/appearance/`：外观枚举；AppPersonality、AppTheme、AccentId；代表文件：`AppPersonality.kt`。
`domain/model/error/`：类型化错误；RateLimitException、RefreshError；代表文件：`RateLimitException.kt`。
`domain/model/installation/`：已装应用与安装模型；绑定、进度、可用性；代表文件：`InstalledApp.kt`。
`domain/model/mirror/`：镜像配置与状态模型；FastestMirror；代表文件：`MirrorConfig.kt`。
`domain/model/repository/`：仓库领域模型；收藏、隐藏、发现分页；代表文件：`DiscoveryPlatform.kt`。
`domain/model/reviews/`：评论模型；RatingSummary、Review、ReviewsPage；代表文件：`Review.kt`。
`domain/model/settings/`：设置模型；语言、代理、翻译提供方；代表文件：`AppLanguage.kt`。
`domain/model/smart_detect/`：智能匹配预览模型；MatchingPreview；代表文件：`MatchingPreview.kt`。
`domain/model/system/`：平台与架构枚举；Platform、SystemArchitecture；代表文件：`Platform.kt`。
`domain/model/transfer/`：导入导出模型；Obtainium 数据结构；代表文件：`ExportedApp.kt`。
`domain/network/`：网络契约；Downloader、DigestVerifier、ProxyTester；代表文件：`Downloader.kt`。
`domain/repository/`：仓库接口；会话、收藏、已装应用与设置；代表文件：`InstalledAppsRepository.kt`。
`domain/repository/ReadmeFileCatalog.kt`：README 路径清单契约；调用方只拿到路径列表。
`domain/repository/DescriptionTranslationRepository.kt`：默认简介翻译契约。
`domain/system/`：系统能力接口；安装、下载编排、包监控；代表文件：`DownloadOrchestrator.kt`。
`domain/use_cases/`：已装应用同步用例；SyncInstalledAppsUseCase；代表文件：`SyncInstalledAppsUseCase.kt`。
`domain/utils/`：纯逻辑；asset 匹配、版本比较、RepoIdCodec；代表文件：`RepoIdCodec.kt`。
`domain/utils/ReadmeLanguageResolver.kt`：语言标签归一化、中文检测与 README 路径选择。
`domain/model/translation/TranslationResult.kt`：翻译结果与检测到的源语言。

## 边界
domain 不依赖其他模块；只导入 stdlib 与 coroutines。
data 与 presentation 依赖 domain；feature 各层也依赖 domain。
仓库接口与模型从 domain 流向 data。
data 实现接口；把网络与数据库数据转成 domain 模型。
presentation 读取模型并渲染 UI。
这样分层让业务规则独立于平台与框架。

[PROTOCOL]: Update this header on change, then check AGENTS.md

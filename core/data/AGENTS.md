# data/
> L2 | Parent: ../AGENTS.md

## 成员
`data/cache/`：缓存容量与淘汰；CacheManager；代表文件：`CacheManager.kt`。
`data/data_source/`：TokenStore 接口；代表文件：`TokenStore.kt`。
`data/data_source/impl/`：DefaultTokenStore；KSafe 存储；兼容 DataStore 迁移；代表文件：`DefaultTokenStore.kt`。
`data/di/`：Koin 模块；coreModule、networkModule、databaseModule；代表文件：`SharedModule.kt`。
`data/download/`：下载实现；分块续传、进度节流、源重取；代表文件：`MultiSourceDownloaderImpl.kt`。
`data/dto/`：网络 DTO；GitHub、Forgejo、后端与镜像响应；代表文件：`BackendRepoResponse.kt`。
`data/dto/GithubTreeResponse.kt`：GitHub 树响应；供 README 路径清单解码。
`data/dto/GithubTreeEntry.kt`：GitHub 树条目；路径与类型。
`data/local/`：桌面应用数据路径；DesktopAppDataPaths；代表文件：`DesktopAppDataPaths.kt`。
`data/local/data_store/`：DataStore 创建；偏好与公告存储；代表文件：`createDataStore.kt`。
`data/local/db/`：Room 数据库；AppDatabase、initDatabase；代表文件：`AppDatabase.kt`。
`data/local/db/dao/`：Room DAO；收藏、安装、星标、缓存查询；代表文件：`InstalledAppDao.kt`。
`data/local/db/entities/`：Room 实体；缓存、安装、历史记录；代表文件：`InstalledAppEntity.kt`。
`data/local/db/migrations/`：Room 迁移；MIGRATION_1_2 至 MIGRATION_20_21；代表文件：`Migrations.kt`。
`data/logging/`：Kermit 日志实现；KermitLogger；代表文件：`KermitLogger.kt`。
`data/mappers/`：DTO 到领域模型映射；release、评论、安装应用；代表文件：`GithubRepoMapper.kt`。
`data/mirror/`：镜像仓库与延迟探测；BundledMirrors；代表文件：`MirrorRepositoryImpl.kt`。
`data/model/`：平台枚举；LinuxTerminal、LinuxPackageType；代表文件：`LinuxTerminal.kt`。
`data/network/`：Ktor 客户端与 API；GitHub、Forgejo、后端、镜像；代表文件：`HttpClientFactory.kt`。
`data/network/interceptor/`：Ktor 拦截器；主机 token、限流、未授权；代表文件：`HostTokenInterceptor.kt`。
`data/repository/`：领域仓库实现；Room、网络与文件协同；代表文件：`InstalledAppsRepositoryImpl.kt`。
`data/repository/ReadmeFileCatalogImpl.kt`：GitHub 树与 Forgejo 目录清单；空结果也缓存。
`data/repository/DescriptionTranslationRepositoryImpl.kt`：默认简介翻译；按应用语言与提供方缓存。
`data/translation/`：翻译器实现；Google 免费端点与 Microsoft 订阅端点；代表文件：`GoogleTranslator.kt`。
`data/secure/`：加密存储；KSafeSafe、DataStoreToKSafeMigrator；代表文件：`KSafeSafe.kt`。
`data/services/`：平台服务实现；安装、下载、调度、通知；代表文件：`DefaultDownloadOrchestrator.kt`。
`data/services/dhizuku/`：Dhizuku binder 客户端；DhizukuServiceManager；代表文件：`DhizukuServiceManager.kt`。
`data/services/dhizuku/model/`：Dhizuku 状态模型；DhizukuStatus；代表文件：`DhizukuStatus.kt`。
`data/services/external/`：外部应用扫描；签名指纹与来源判定；代表文件：`AndroidExternalAppScanner.kt`。
`data/services/installer/`：安装器分发；Shizuku、Dhizuku、静默与外部安装；代表文件：`SilentInstallerDispatcher.kt`。
`data/services/root/`：Root 服务桥接；RootServiceManager；代表文件：`RootServiceManager.kt`。
`data/services/root/model/`：Root 状态模型；RootStatus；代表文件：`RootStatus.kt`。
`data/services/shizuku/`：Shizuku binder 客户端；ShizukuServiceManager；代表文件：`ShizukuServiceManager.kt`。
`data/services/shizuku/model/`：Shizuku 状态模型；ShizukuStatus；代表文件：`ShizukuStatus.kt`。
`data/utils/`：平台工具；启动器、浏览器、剪贴板、分享；代表文件：`AndroidAppLauncher.kt`。

## 边界
data 依赖 domain 与 data-aidl。
Android source set 额外依赖 Shizuku、Dhizuku 与 hidden API。
feature 的 data 层、androidApp、composeApp 依赖 data。
网络 DTO 从 Ktor 进入 data；mapper 转成 domain 模型；Room DAO 提供本地数据。
Koin 把仓库实现绑定到 domain 接口；上层只拿到接口。
AIDL 只承担 Android 静默安装的跨进程调用。

[PROTOCOL]: Update this header on change, then check AGENTS.md

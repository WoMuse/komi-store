# build-logic/
> L2 | Parent: ../AGENTS.md

## 成员
`settings.gradle.kts`：独立构建设置；加载根版本目录；包含 convention 子项目。
`gradle.properties`：并行构建与缓存；按需配置开启。
`convention/build.gradle.kts`：插件注册；九个约定插件 ID 与实现类。
`ProjectExt.kt`：libs 扩展；暴露 VersionCatalog。
`PathUtil.kt`：路径转换；pathToPackageName 与 pathToResourcePrefix。
`KotlinMultiplatform.kt`：KMP 目标配置；Android 与 JVM；opt-in 参数。
`KotlinJvmTarget.kt`：JVM 目标配置；jvm() 声明。
`KotlinAndroidTarget.kt`：Android KMP 目标；namespace、compileSdk 与 minSdk。
`KotlinAndroid.kt`：Android 公共配置；Java 17、lint 与 warningsAsErrors。
`AndroidCompose.kt`：Compose 依赖配置；Compose BOM 与 tooling。
`StabilityAnalyzer.kt`：稳定性分析器配置；ignoreNonRegressiveChanges 开启。
`AndroidApplicationConventionPlugin.kt`：Android 应用插件；applicationId、minify 与 R8 规则。
`AndroidApplicationComposeConventionPlugin.kt`：应用 Compose 插件；叠加 Compose 与 tooling。
`AndroidLibraryConventionPlugin.kt`：Android 库插件；namespace 与 Kotlin Android 配置。
`KmpLibraryConventionPlugin.kt`：KMP 库插件；Android 目标与 serialization。
`CmpLibraryConventionPlugin.kt`：CMP 库插件；Compose 依赖与稳定性分析。
`CmpFeatureConventionPlugin.kt`：功能模块插件；core/presentation 与 Koin、导航依赖。
`BuildKonfigConventionPlugin.kt`：BuildKonfig 插件；GITHUB_CLIENT_ID 与版本字段。
`RoomConventionPlugin.kt`：Room 插件；KSP、schema 目录与 bundled sqlite。
`QualityConventionPlugin.kt`：质量插件；detekt 与 kover。

## 边界
build-logic 是独立 included build；不依赖业务模块。
约定插件读取 gradle/libs.versions.toml。
各模块通过别名应用插件；统一 SDK、Java 与依赖版本。
重复配置集中到 convention 插件。
版本目录是唯一版本来源。

[PROTOCOL]: Update this header on change, then check AGENTS.md

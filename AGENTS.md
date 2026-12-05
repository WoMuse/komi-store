# Komi Store - GitHub 与 Forgejo 应用的开源应用商店

Kotlin 2.4.20 + Compose Multiplatform 1.12.2 + Koin 4.2.2 + Ktor 3.6.0 + Room 2.8.4 + AGP 9.4.1。包名 `zed.rainxch.githubstore`。JDK 21+，Android 最低 API 26，桌面端覆盖 Windows、macOS、Linux。

<directory>
composeApp/ - 共享应用代码与桌面入口。2 个 source set：commonMain、jvmMain。含导航、DI 装配、深链解析。
androidApp/ - Android 应用壳。含 MainActivity、GithubStoreApp、Manifest、R8 规则。
core/ - 核心层。4 个子模块：domain、data、data-aidl、presentation。
core/domain/ - 接口、模型与纯逻辑。禁止框架导入。
core/data/ - 仓库实现、Ktor 客户端、Room、Koin 模块、平台实现。
core/data-aidl/ - Android AIDL 绑定。
core/presentation/ - Personality 设计系统、Komi* 组件、14 语言字符串。
feature/ - 14 个功能。每个功能由 domain、data、presentation 组合，部分只有 presentation。
konsist-test/ - 架构规则测试。
build-logic/convention/ - Gradle 约定插件。
docs/ - 架构、检查、代码风格与质量研究文档。
gradle/ - 版本目录与构建参数。
</directory>

<config>
settings.gradle.kts - 声明全部 Gradle 模块。
build.gradle.kts - 根构建脚本。
gradle/libs.versions.toml - 依赖版本与版本目录。
gradle.properties - Gradle 运行参数。
.editorconfig - 编辑器与格式约定。
docs/code-style.md - 完整代码规则与示例。
</config>

## 构建与运行

```bash
./gradlew :androidApp:assembleDebug     # 构建 Android APK
./gradlew :composeApp:run               # 运行桌面端
```

登录使用 `local.properties` 中的 `GITHUB_CLIENT_ID`（若已设置）。

## 提交前检查

CI 在每次 PR 上运行下列检查。已有问题记录在提交的基线中，只有新增问题会失败。

```bash
./gradlew spotlessApply                  # 格式化改动的文件
./gradlew compileKotlinJvm compileAndroidMain :androidApp:compileDebugKotlin jvmTest detekt :konsist-test:test
./gradlew lintDebug lintAndroidMain
./gradlew stabilityCheck                 # 单独调用，在编译之后运行
```

Claude Code 中 `/verify` 运行相同步骤。CI 还用 agnix 检查 agent 文档。细则与基线规则见 `docs/agents/checks.md`。

## 工具不检查的规则

完整规则与示例见 `docs/code-style.md`。这些规则适用于几乎所有改动：

- 屏幕由 `FooRoot` 收集状态与事件，调用无状态的 `FooScreen(state, onAction, modifier)`。
- ViewModel 暴露单个 `state: StateFlow`，接收单个 `onAction(FooAction)`，用密封的 `FooAction`，并通过 `Channel` 发送一次性效果。
- 错误使用类型化表示，并在 UI 中转成字符串资源。禁止显示 `Throwable.message`，禁止把 suspend 调用包进 `runCatching`。
- 使用 `Komi*` 组件与 `LocalPersonality` token。禁止 `MaterialTheme` 与颜色字面量。
- 所有用户可见文本与内容描述来自 `Res.string`。
- 禁止 KDoc 与复述代码的注释。只注释非显然的不变式与 workaround。禁止 em-dash。
- 禁止猜测 API、版本与 flag。先读代码或文档。

## GEB 文档体系

地图即地形。代码是机器相位，文档是语义相位。两相同构。

- L1：本文件。项目宪法、全局地图、技术栈。
- L2：各模块 `AGENTS.md`。成员清单、接口、父链接。
- L3：源文件头契约。INPUT、OUTPUT、POS。

修改代码后更新文档。修改文档后校验代码。

GEB L3 头契约用行注释书写，写成 `// [INPUT]`、`// [OUTPUT]`、`// [POS]`、`// [PROTOCOL]`。
不要用 KDoc 写头契约。ktlint 禁止游离的顶层 KDoc。

每个 L2 与 L3 文件末尾必须保留这一行：

```
[PROTOCOL]: Update this header on change, then check AGENTS.md
```

## 按需阅读

- `docs/agents/architecture.md`：分层、导航、DI、核心仓库、新增功能。
- `docs/agents/checks.md`：CI 检查、基线、警告即错误、稳定性分析器。
- `docs/agents/sign-in.md`：OAuth handoff、设备流、PAT、`X-GitHub-Token` 头。
- `docs/agents/forges.md`：Codeberg 与 Forgejo 客户端、按主机 token、`RepoIdCodec`。
- `docs/agents/releases-and-assets.md`：release、asset 与已安装应用的匹配。
- `docs/agents/platform.md`：静默安装、本地网络访问、桌面日志、加密存储、Gradle 内存。
- `docs/agents/translation.md`：翻译服务提供方。
- `docs/agents/reviews.md`：评分与评论、后端 API 契约。
- `docs/agents/distribution.md`：安装包、签名、Homebrew 与 WinGet（维护者）。
- `feature/<name>/CLAUDE.md`：单个功能的深度笔记。
- `docs/quality/findings.md`：规则背后的研究。

[PROTOCOL]: Update this header on change, then check AGENTS.md

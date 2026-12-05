# Komi Store CN 分支

Komi Store 是一个跨平台的开源应用商店，用于发现和安装发布在 GitHub、Codeberg 以及其它 Forgejo / Gitea 托管平台上的应用。

本分支（`CN`）基于上游项目 Fork 而来，**上游项目**：[komi-store/komi-store](https://github.com/komi-store/komi-store)。

## 当前分支的提供范围

> [!IMPORTANT]
> 本分支目前**只提供 Windows 便携版（windows-portable）**，不需要安装，解压即可运行。
>
> Android、macOS、Linux 以及其它安装包请前往**上游项目**下载：
> [https://github.com/komi-store/komi-store/releases](https://github.com/komi-store/komi-store/releases)

### Windows 便携版

- 文件名：`Komi-Store-windows-portable-CN1.9.5.zip`
- 版本：`CN1.9.5`（安装包内部版本号为 `1.9.5`）
- 下载：[Komi-Store-windows-portable-CN1.9.5.zip](https://github.com/WoMuse/komi-store/releases/download/V1.9.5/Komi-Store-windows-portable-CN1.9.5.zip)（约 186 MB）
- Release 页面：[V1.9.5](https://github.com/WoMuse/komi-store/releases/tag/V1.9.5)
- 使用方法：解压到任意目录，双击 `Komi-Store.exe` 启动。
- 卸载方法：关闭应用后直接删除解压目录。应用配置仍存放在当前用户的标准应用数据目录。

## 上游原有功能

以下功能来自上游项目，本分支完整保留：

- **智能发现**：浏览推荐与探索应用流。
- **最近发布**：查看近期更新的项目。
- **版本浏览与安装**：查看 Release、选择资产并安装。
- **下载镜像系统**：多源下载与延迟探测，提升下载成功率。
- **丰富的详情页**：README、统计、平台资产、安装状态与更新提示。
- **应用管理**：已安装应用列表、更新检查与绑定状态。
- **收藏**：本地收藏与星标管理。
- **设置调整**：外观、代理、翻译服务与语言等。
- **本地化**：界面支持 14 种语言。
- **网络与性能**：缓存、分块下载、限流处理与静默安装。

技术栈：Kotlin Multiplatform + Compose Multiplatform，一套代码覆盖 Android（最低 API 26）与桌面端（Windows、macOS、Linux），应用包名 `zed.rainxch.githubstore`。

## CN 分支新增与修复

### 1. README 语言解析修复（对应上游 issue #1306）

问题：应用语言设为简体中文时，详情页仍显示英文 `README.md`；README 中的语言切换链接会触发机器翻译或直接打开浏览器，项目自带的 `README.zh-CN.md` 始终无法被读取。

修复内容：

- 新增 README 文件清单仓库：GitHub 侧通过一次 `git/trees?recursive=1` 列出文件，Forgejo 侧列出 root、`.github`、`docs`、`doc` 目录；结果（包括空结果）均缓存，不再逐个请求不存在的路径。
- 统一文件名与语言标签归一化：`README.zh-CN.md`、`README.zh_CN.md`、`README.zh-Hans.md`、`README.CN.md` 以及子目录中的同名变体都能匹配。
- 初始 README 按应用语言选择；点击 `中文` / `简体中文` 等链接时，优先在应用内加载仓库自带的对应语言 README，找不到时才回退到机器翻译；无法识别的语言标签改为在应用内打开 Markdown，而不是跳到系统浏览器。
- 消除了详情页打开时连续多个 404 探测请求。

### 2. 卡片简介自动翻译

问题：早期实现直接取 README 首段作为卡片简介，很多项目的首段是语言切换链接，导致简介显示成 `[ English ]… [ Deutsch ]…` 之类的内容。

调整内容：

- 简介来源改回项目默认简介（`repository.description`），不再从 README 提取。
- 根据应用所选语言自动翻译默认简介；英文界面不翻译，检测到源语言与目标语言一致时不翻译。
- 翻译服务沿用应用已有配置：
  - **Google**：使用免费翻译接口，无需密钥。针对当前网络将端点调整为可访问的 `translate.google.com`。
  - **Microsoft**：使用你在设置中配置的订阅密钥（免费额度）；未配置密钥时回退到 Google。
- 翻译结果按「文本 + 目标语言 + 服务提供方」缓存；网络失败只记录告警，不影响应用运行，也不写入缓存。
- 应用范围：详情页头部简介，以及发现、排行榜、搜索列表中的项目卡片。

### 3. 文档与工程维护

- 新增 GEB 分形文档体系：项目宪法 `AGENTS.md`（L1）、各模块 `AGENTS.md`（L2）、源文件头契约（L3），代码与文档保持同构。
- 补齐 README 路径解析、翻译与卡片简介相关的单元测试。
- 版本号调整为 `CN1.9.5`；桌面安装包使用合规的数字版本 `1.9.5`。

## 从源码构建

需要 JDK 21 与 Android SDK。

```bash
# Windows 便携版（生成免安装目录，输出在 composeApp/build/compose/binaries/main/app）
./gradlew :composeApp:createDistributable

# 桌面安装包（Exe / Msi）
./gradlew :composeApp:packageDistributionForCurrentOS

# Android APK
./gradlew :androidApp:assembleDebug
```

提交前检查：

```bash
./gradlew spotlessApply
./gradlew compileKotlinJvm compileAndroidMain :androidApp:compileDebugKotlin jvmTest detekt :konsist-test:test
./gradlew stabilityCheck
```

## 来源与开源说明

- **上游项目**：[komi-store/komi-store](https://github.com/komi-store/komi-store)，由 rainxchzed 创建，现有维护者包括 illumiat、KelvinCrag、YumeYuka 等，详见上游 README。
- **许可证**：本项目沿用上游的 [Apache License 2.0](LICENSE)。你可以依据该许可证使用、修改和分发本分支代码。
- **修改声明**：`CN` 分支中的新增与修改内容由本分支维护者提供，不代表上游项目团队的立场或承诺。上游问题 #1306 的原始报告与讨论归功于其提交者。
- **第三方组件**：运行时附带的 JDK 与各依赖库保留其各自的许可证文本，可在便携包内 `runtime/legal/` 目录查看。
- **商标与名称**：Komi Store 名称及相关标识归上游项目所有；本分支仅作衍生使用。

## 免责声明

Komi Store 仅帮助你发现并下载第三方开发者已经发布在 GitHub、Codeberg 等平台上的 Release 资产。这些下载内容的安全性、行为与后果由各自的作者和发布者负责，而非本项目。

使用 Komi Store 即表示你理解并同意：安装和运行任何下载软件的风险由你自行承担。本项目不审查、不验证、也不保证任何安装包是安全的、无恶意软件的或适用于特定用途。

---

如需 Android、macOS、Linux 版本，请访问[上游项目发布页](https://github.com/komi-store/komi-store/releases)。

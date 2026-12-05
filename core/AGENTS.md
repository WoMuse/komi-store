# core/
> L2 | Parent: ../AGENTS.md

## 成员
`domain/`：接口、模型与纯逻辑；无框架导入；代表文件：`Platform.kt`。
`data/`：仓库实现；Ktor、Room、Koin 与平台适配；代表文件：`SharedModule.kt`。
`data-aidl/`：Android AIDL 绑定；Shizuku 与 Dhizuku 安装接口；代表文件：`IShizukuInstallerService.aidl`。
`presentation/`：Personality 设计系统；Komi 组件与 14 语言字符串；代表文件：`Personality.kt`。

## 边界
core 由 domain、data、data-aidl、presentation 四个模块组成。
domain 定义契约；data 实现契约；presentation 消费 domain 模型。
data 依赖 data-aidl 完成 Android 静默安装。
feature 与 App 入口按层依赖 core 子模块。
分层让平台差异停在 data；UI 保持可复用。

[PROTOCOL]: Update this header on change, then check AGENTS.md

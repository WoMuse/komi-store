# data-aidl/
> L2 | Parent: ../AGENTS.md

## 成员
`dhizuku/IDhizukuInstallerService.aidl`：Dhizuku 安装绑定；installPackage、uninstallPackage、destroy；参数 expectedPackageName、expectedVersionCode。
`shizuku/IShizukuInstallerService.aidl`：Shizuku 安装绑定；installPackage、uninstallPackage、destroy；参数 ParcelFileDescriptor、fileSize、installerPackageName。

## 边界
data-aidl 只含两个 AIDL 文件；不依赖其他模块。
data 的 androidMain 依赖 data-aidl。
binder 从 Shizuku 与 Dhizuku 服务接收 ParcelFileDescriptor。
安装与卸载结果以 int 返回 data 的 installer 实现。
独立模块隔离 Android IPC 类型；commonMain 不接触 binder。

[PROTOCOL]: Update this header on change, then check AGENTS.md

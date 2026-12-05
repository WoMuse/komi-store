# auth/
> L2 | Parent: ../AGENTS.md

## 成员
`domain/`：登录契约与错误模型。
`AuthenticationRepository.kt`：登录、轮询与令牌交换契约。
`AuthPath.kt`：后端代理与直连路径。
`DeviceFlowStart.kt`：设备流启动结果。
`DevicePollResult.kt`：设备流轮询结果。
`WebAuthRegistration.kt`：OAuth 注册结果与 state。
`AuthException.kt`：登录异常类型。
`PatRejectedException.kt`：PAT 拒绝异常。
`RejectedKind.kt`：PAT 拒绝类型。
`data/`：PKCE、接口与仓储实现。
`PkceGenerator.kt`：S256 PKCE 三元组生成。
`GitHubAuthApi.kt`：设备流与 PAT 请求。
`WebAuthApi.kt`：OAuth 注册与 handoff 交换。
`AuthenticationRepositoryImpl.kt`：三条登录路径编排。
`AuthErrors.kt`：异常转换与回退判定。
`SharedModule.kt`：Koin 模块装配。
`presentation/`：登录界面与状态编排。
`AuthenticationRoot.kt`：收集状态与事件。
`AuthenticationViewModel.kt`：倒计时、轮询与 deep link 消费。
`AuthDeepLinkBus.kt`：应用级 deep link 桥接。
`mapper/AuthErrorMapper.kt`：异常映射为 AuthError。
`model/AuthLoginState.kt`：登录状态密封接口。
`model/PatError.kt`：PAT 错误类型。

## 边界
domain 依赖 core/domain；data 再依赖 core/data。
presentation 依赖 core/presentation；异常映射为字符串资源。
入口为 GithubStoreGraph.AuthenticationScreen；deep link 经 AuthDeepLinkBus 进入 ViewModel。
TokenStore 接收令牌；Web OAuth 为主路径，设备流与 PAT 为回退。
深度笔记见 CLAUDE.md。
[PROTOCOL]: Update this header on change, then check AGENTS.md

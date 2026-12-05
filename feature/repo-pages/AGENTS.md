# repo-pages/
> L2 | Parent: ../AGENTS.md

## 成员
`domain/`：仓库子页契约与模型。
`RepoPagesRepository.kt`：子页查询契约；调用返回 Result。
`RepoIssue.kt`：Issue 条目模型。
`RepoIssueDetail.kt`：Issue 详情模型。
`IssueComment.kt`：评论模型。
`IssuesPage.kt`：分页结果模型。
`SecurityOverview.kt`：安全概览模型。
`RepoPullRequest.kt`：Pull Request 模型。
`data/`：GitHub REST 直连实现。
`RepoPagesRepositoryImpl.kt`：REST 请求与分页。
`RepoPagesMappers.kt`：DTO 转领域模型。
`SharedModule.kt`：Koin 模块装配。
`dto/IssueDto.kt`：Issue 响应实体。
`dto/SecurityAdvisoryDto.kt`：安全公告响应实体。
`presentation/`：四个子页面。
`issues/IssuesRoot.kt`：Issues 列表页。
`issues/IssuesViewModel.kt`：筛选与分页。
`issuedetail/IssueDetailRoot.kt`：Issue 详情页。
`issuedetail/IssueDetailViewModel.kt`：评论与投票。
`security/SecurityRoot.kt`：安全页面。
`security/SecurityViewModel.kt`：公告与 SECURITY.md 读取。
`pulls/PullsRoot.kt`：Pull Request 列表页。
`pulls/PullsViewModel.kt`：分页与结束判定。
`components/RepoPagesTopBar.kt`：共享顶栏。
`components/RepoMarkdown.kt`：Markdown 渲染。

## 边界
domain 依赖 core/domain；data 再依赖 core/data。
presentation 依赖 core/presentation；数据直连 GitHubClientProvider。
入口为 RepoIssuesScreen、RepoIssueDetailScreen、RepoSecurityScreen、RepoPullsScreen。
Details 统计卡片打开这些页面；不经过后端代理。
深度笔记见 CLAUDE.md。
[PROTOCOL]: Update this header on change, then check AGENTS.md

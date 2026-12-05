# dev-profile/
> L2 | Parent: ../AGENTS.md

## 成员
`domain/`：开发者资料与仓库模型。
`DeveloperProfileRepository.kt`：资料与仓库查询契约。
`DeveloperProfile.kt`：用户与组织模型。
`DeveloperRepository.kt`：仓库列表模型。
`ContributionCalendar.kt`：贡献日历模型。
`RepoFilterType.kt`：仓库筛选类型。
`RepoSortType.kt`：仓库排序类型。
`data/`：仓储实现与实体映射。
`DeveloperProfileRepositoryImpl.kt`：后端优先与 GitHub 回退。
`SharedModule.kt`：Koin 模块装配。
`dto/ContributionsResponse.kt`：贡献日历响应实体。
`mappers/UserProfileNetworkToDomain.kt`：用户资料映射。
`presentation/`：开发者主页与筛选界面。
`DeveloperProfileRoot.kt`：收集状态与事件。
`DeveloperProfileViewModel.kt`：加载、筛选与排序。
`DeveloperProfileState.kt`：屏幕状态。
`DeveloperProfileAction.kt`：动作密封接口。
`components/ContributionCalendar.kt`：贡献日历绘制。
`components/FilterSortControls.kt`：筛选与排序控件。
`components/DeveloperRepoItem.kt`：仓库条目。

## 边界
domain 依赖 core/domain；data 再依赖 core/data。
presentation 依赖 core/presentation；实体经 mapper 转为 UI 模型。
入口为 GithubStoreGraph.DeveloperProfileScreen(username)。
资料与仓库来自后端和 GitHub；贡献日历来自 github-contributions-api.jogruber.de。
深度笔记见 CLAUDE.md。
[PROTOCOL]: Update this header on change, then check AGENTS.md

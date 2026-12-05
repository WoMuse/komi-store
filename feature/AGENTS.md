# feature/
> L2 | Parent: ../AGENTS.md

## 成员
`apps/`：已安装应用列表与更新；含 domain、data、presentation。
`auth/`：GitHub 登录与令牌保存；含 domain、data、presentation。
`details/`：仓库详情与安装流程；含 domain、data、presentation。
`dev-profile/`：开发者主页与仓库列表；含 domain、data、presentation。
`favourites/`：本地收藏与星标导入；仅 presentation 有源码。
`feed/`：Explore 分页应用流；含 domain、data、presentation。
`home/`：Top Charts 分类榜单；含 domain、data、presentation。
`profile/`：账号入口与公告；仅 presentation 有源码。
`recently-viewed/`：本地浏览历史；仅 presentation 有源码。
`repo-pages/`：仓库 Issues 与 Security 页面；含 domain、data、presentation。
`reviews/`：评分与评论页面；仅 presentation 有源码。
`search/`：应用搜索与筛选；含 domain、data、presentation。
`starred/`：本地星标列表；仅 presentation 有源码。
`tweaks/`：应用设置与关于页；仅 presentation 有源码。

## 边界
各功能只依赖 core 模块与自身子层。
功能之间不互相依赖。
共享模型和组件下沉到 core 层。
路由统一在 GithubStoreGraph 声明。
[PROTOCOL]: Update this header on change, then check AGENTS.md

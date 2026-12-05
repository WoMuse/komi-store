// [INPUT]: 无外部依赖；仅声明自身子类型
// [OUTPUT]: 提供 MainAction 密封接口与两个关闭动作
// [POS]: 在 composeApp 定义根界面事件；由 MainViewModel 消费
// [PROTOCOL]: Update this header on change, then check AGENTS.md
package zed.rainxch.githubstore

sealed interface MainAction {
    data object DismissRateLimitDialog : MainAction

    data object DismissSessionExpiredDialog : MainAction
}

// [INPUT]: 无外部依赖；仅声明自身子类型
// [OUTPUT]: 提供 DeepLinkDestination 密封接口与全部目标类型
// [POS]: 在 app.deeplink 定义目标模型；由 DeepLinkParser 产出
// [PROTOCOL]: Update this header on change, then check AGENTS.md
package zed.rainxch.githubstore.app.deeplink

sealed interface DeepLinkDestination {
    data class Repository(
        val owner: String,
        val repo: String,
    ) : DeepLinkDestination

    data object Home : DeepLinkDestination

    data object Apps : DeepLinkDestination

    data class AuthHandoff(
        val handoffId: String,
        val state: String,
    ) : DeepLinkDestination

    data class AuthError(
        val reason: String,
        val state: String,
    ) : DeepLinkDestination

    data object Tweaks : DeepLinkDestination

    data object Feedback : DeepLinkDestination

    data object About : DeepLinkDestination

    data object TweaksLicenses : DeepLinkDestination

    data object Search : DeepLinkDestination

    data object Favourites : DeepLinkDestination

    data object RecentlyViewed : DeepLinkDestination

    data object None : DeepLinkDestination
}

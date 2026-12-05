// [INPUT]: 依赖 Koin 的 startKoin 与 KoinAppDeclaration
// [OUTPUT]: 提供 initKoin 函数
// [POS]: 在 app.di 装配全部模块；由桌面端与 Android 端调用
// [PROTOCOL]: Update this header on change, then check AGENTS.md
package zed.rainxch.githubstore.app.di

import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration
import zed.rainxch.apps.data.di.appsModule
import zed.rainxch.auth.data.di.authModule
import zed.rainxch.core.data.di.coreModule
import zed.rainxch.core.data.di.corePlatformModule
import zed.rainxch.core.data.di.databaseModule
import zed.rainxch.core.data.di.networkModule
import zed.rainxch.details.data.di.detailsModule
import zed.rainxch.devprofile.data.di.devProfileModule
import zed.rainxch.feed.data.di.feedModule
import zed.rainxch.home.data.di.homeModule
import zed.rainxch.repopages.data.di.repoPagesModule
import zed.rainxch.search.data.di.searchModule

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            mainModule,
            corePlatformModule,
            coreModule,
            networkModule,
            databaseModule,
            viewModelsModule,
            whatsNewModule,
            appsModule,
            authModule,
            detailsModule,
            devProfileModule,
            homeModule,
            feedModule,
            repoPagesModule,
            searchModule,
        )
    }
}

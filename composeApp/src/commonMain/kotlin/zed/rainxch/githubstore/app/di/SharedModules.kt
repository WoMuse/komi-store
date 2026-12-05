// [INPUT]: 依赖 Koin 的 module 构造器；依赖 MainViewModel 构造器
// [OUTPUT]: 提供 mainModule 模块
// [POS]: 在 app.di 注册根 ViewModel；与 ViewModelsModule 分工
// [PROTOCOL]: Update this header on change, then check AGENTS.md
package zed.rainxch.githubstore.app.di

import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import zed.rainxch.githubstore.MainViewModel

val mainModule: Module =
    module {
        viewModel {
            MainViewModel(
                tweaksRepository = get(),
                installedAppsRepository = get(),
                rateLimitRepository = get(),
                syncUseCase = get(),
                userSessionRepository = get(),
                logger = get(),
                localizationManager = get(),
            )
        }
    }

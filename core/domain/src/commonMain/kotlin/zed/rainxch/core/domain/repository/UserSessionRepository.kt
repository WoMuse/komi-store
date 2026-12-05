// [INPUT]: 依赖 kotlinx.coroutines 的 Flow；依赖 SessionSnapshot 与 UserProfile
// [OUTPUT]: 提供 UserSessionRepository 接口
// [POS]: 在 core.domain 定义会话契约；由 core.data 实现
// [PROTOCOL]: Update this header on change, then check AGENTS.md
package zed.rainxch.core.domain.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharedFlow
import zed.rainxch.core.domain.model.account.SessionSnapshot
import zed.rainxch.core.domain.model.account.UserProfile

interface UserSessionRepository {
    fun isUserLoggedIn(): Flow<Boolean>

    fun getUser(): Flow<UserProfile?>

    suspend fun isCurrentlyUserLoggedIn(): Boolean

    val lastKnownSession: SessionSnapshot?

    suspend fun primeSession()

    fun clearLastKnownSession()

    val sessionExpiredEvent: SharedFlow<Unit>

    suspend fun notifySessionExpired(tokenKey: String?)

    suspend fun notifyRequestSucceeded(tokenKey: String?)

    suspend fun logout()
}

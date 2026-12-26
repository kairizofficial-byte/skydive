package com.skydive.vault.vault

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.UUID

data class AuthState(
    val isLoggedIn: Boolean = false,
    val isOnboarding: Boolean = true,
    val userId: String? = null,
    val email: String? = null,
    val recoveryCode: String? = null
)

class VaultManager private constructor(private val context: Context?) {

    private val _authState = MutableStateFlow(AuthState())
    val authState: StateFlow<AuthState> = _authState

    private val prefs by lazy {
        context?.getSharedPreferences("skydive_prefs", Context.MODE_PRIVATE)
    }

    companion object {
        @Volatile
        private var INSTANCE: VaultManager? = null

        fun getInstance(context: Context?): VaultManager {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: VaultManager(context).also { INSTANCE = it }
            }
        }
    }

    fun setOnboardingComplete() {
        _authState.value = _authState.value.copy(isOnboarding = false)
        prefs?.edit()?.putBoolean("onboarding_complete", true)?.apply()
    }

    fun login(email: String, userId: String, recoveryCode: String) {
        _authState.value = AuthState(
            isLoggedIn = true,
            isOnboarding = false,
            userId = userId,
            email = email,
            recoveryCode = recoveryCode
        )
    }

    fun logout() {
        _authState.value = AuthState()
        prefs?.edit()?.clear()?.apply()
    }

    fun restoreSession() {
        val saved = prefs?.getBoolean("onboarding_complete", false) ?: false
        _authState.value = _authState.value.copy(isOnboarding = !saved)
    }
}
package com.skydive.vault.presentation.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.skydive.vault.core.domain.FaithProfile
import com.skydive.vault.core.faith.FaithPreferenceManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class OnboardingViewModel(
    private val faithPreferenceManager: FaithPreferenceManager
) : ViewModel() {

    data class OnboardingState(
        val selectedProfile: FaithProfile = FaithProfile.ISLAM,
        val isCompleted: Boolean = false
    )

    private val _state = MutableStateFlow(OnboardingState())
    val state: StateFlow<OnboardingState> = _state

    fun selectProfile(profile: FaithProfile) {
        _state.value = _state.value.copy(selectedProfile = profile)
    }

    fun completeOnboarding() {
        viewModelScope.launch {
            faithPreferenceManager.setActiveProfile(_state.value.selectedProfile)
            _state.value = _state.value.copy(isCompleted = true)
        }
    }

    fun saveAndFinish() {
        completeOnboarding()
    }
}
package com.skydive.vault.ui.feature.onboarding

import androidx.compose.runtime.Composable
import com.skydive.vault.core.domain.FaithProfile
import com.skydive.vault.presentation.onboarding.MultiFaithOnboardingScreen

@Composable
fun OnboardingScreen(
    selectedProfile: FaithProfile = FaithProfile.ISLAM,
    onSelectProfile: (FaithProfile) -> Unit = {},
    onComplete: () -> Unit = {}
) {
    MultiFaithOnboardingScreen(
        selectedProfile = selectedProfile,
        onSelectProfile = onSelectProfile,
        onComplete = onComplete
    )
}
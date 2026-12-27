package com.skydive.vault.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.skydive.vault.core.faith.FaithProfile
import com.skydive.vault.core.domain.RoutineProfile
import com.skydive.vault.ui.feature.onboarding.LoginScreen
import com.skydive.vault.ui.feature.onboarding.OnboardingScreen
import com.skydive.vault.ui.feature.vault.VaultMainScreen
import com.skydive.vault.ui.settings.SettingsScreen

@Composable
fun SkyDiveNavHost(
    navController: NavHostController = rememberNavController()
) {
    val startDestination = remember { "onboarding" }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable("onboarding") {
            OnboardingScreen(
                selectedProfile = com.skydive.vault.core.faith.FaithProfile.ISLAM,
                onSelectProfile = { /* TODO: Store via ViewModel/DataStore */ },
                onComplete = { navController.navigate("vault") }
            )
        }
        composable("login") {
            LoginScreen()
        }
        composable("vault") {
            VaultMainScreen()
        }
        composable("settings") {
            SettingsScreen(
                currentFaith = com.skydive.vault.core.domain.FaithProfile.ISLAM,
                currentRoutine = com.skydive.vault.core.domain.RoutineProfile.STANDARD,
                onFaithChanged = { },
                onRoutineChanged = { },
                onOverlayToggled = { },
                overlayEnabled = false
            )
        }
    }
}
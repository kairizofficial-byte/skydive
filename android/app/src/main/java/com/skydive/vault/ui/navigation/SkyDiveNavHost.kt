package com.skydive.vault.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.skydive.vault.core.domain.FaithProfile
import com.skydive.vault.core.domain.RoutineProfile
import com.skydive.vault.ui.feature.onboarding.LoginScreen
import com.skydive.vault.ui.feature.onboarding.OnboardingScreen
import com.skydive.vault.ui.feature.home.HomeScreen
import com.skydive.vault.ui.feature.home.RoutinesScreen
import com.skydive.vault.ui.settings.SettingsScreen

@Composable
fun SkyDiveNavHost(
    navController: NavHostController = rememberNavController()
) {
    val startDestination = remember { "home" }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable("onboarding") {
            OnboardingScreen(
                selectedProfile = FaithProfile.ISLAM,
                onSelectProfile = { /* TODO: Store via ViewModel/DataStore */ },
                onComplete = { navController.navigate("vault") }
            )
        }
        composable("login") {
            LoginScreen()
        }
        composable("vault") {
            // Redirect to home for UI rebuild
            navController.navigate("home")
        }
        composable("home") {
            HomeScreen(
                onSettingsClick = { navController.navigate("settings") },
                onNavToRoutines = { navController.navigate("routines") }
            )
        }
        composable("settings") {
            SettingsScreen(
                currentFaith = FaithProfile.ISLAM,
                currentRoutine = RoutineProfile.STANDARD,
                onFaithChanged = { },
                onRoutineChanged = { },
                onOverlayToggled = { },
                overlayEnabled = false
            )
        }
        composable("routines") {
            RoutinesScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
package com.skydive.vault.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.skydive.vault.ui.feature.onboarding.LoginScreen
import com.skydive.vault.ui.feature.vault.VaultMainScreen

@Composable
fun SkyDiveNavHost(
    navController: NavHostController = rememberNavController()
) {
    val startDestination = remember { "login" }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable("login") {
            LoginScreen()
        }
        composable("vault") {
            VaultMainScreen()
        }
    }
}
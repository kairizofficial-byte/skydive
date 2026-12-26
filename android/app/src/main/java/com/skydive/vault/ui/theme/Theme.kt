package com.skydive.vault.ui.theme

import android.content.Context
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightPrimary = Color(0xFF0F4C81)
private val LightOnPrimary = Color(0xFFFFFFFF)
private val LightPrimaryContainer = Color(0xFFE3F2FD)

private val DarkPrimary = Color(0xFF82B1FF)
private val DarkOnPrimary = Color(0xFF000000)
private val DarkPrimaryContainer = Color(0xFF1A237E)

private val LightSecondary = Color(0xFF495057)
private val LightOnSecondary = Color(0xFFFFFFFF)
private val LightSecondaryContainer = Color(0xFFE9ECEF)

private val DarkSecondary = Color(0xFFB0BEC5)
private val DarkOnSecondary = Color(0xFF121212)
private val DarkSecondaryContainer = Color(0xFF263238)

private val LightError = Color(0xFFB00020)
private val LightOnError = Color(0xFFFFFFFF)
private val LightErrorContainer = Color(0xFFF8D0D7)

private val DarkError = Color(0xFFF44337)
private val DarkOnError = Color(0xFFFFFFFF)
private val DarkErrorContainer = Color(0xFFB00020)

private val LightBackground = Color(0xFFF5F5F5)
private val DarkBackground = Color(0xFF121212)

@Composable
fun SkyDiveTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && darkTheme -> dynamicDarkColorScheme(LocalContext.current)
        dynamicColor && !darkTheme -> dynamicLightColorScheme(LocalContext.current)
        darkTheme -> darkColorScheme(
            primary = DarkPrimary,
            onPrimary = DarkOnPrimary,
            primaryContainer = DarkPrimaryContainer,
            secondary = DarkSecondary,
            onSecondary = DarkOnSecondary,
            secondaryContainer = DarkSecondaryContainer,
            error = DarkError,
            onError = DarkOnError,
            errorContainer = DarkErrorContainer,
            background = DarkBackground,
            surface = DarkBackground,
            onBackground = Color(0xFFFFFFFF),
            onSurface = Color(0xFFFFFFFF)
        )
        else -> lightColorScheme(
            primary = LightPrimary,
            onPrimary = LightOnPrimary,
            primaryContainer = LightPrimaryContainer,
            secondary = LightSecondary,
            onSecondary = LightOnSecondary,
            secondaryContainer = LightSecondaryContainer,
            error = LightError,
            onError = LightOnError,
            errorContainer = LightErrorContainer,
            background = LightBackground,
            surface = LightBackground,
            onBackground = Color(0xFF000000),
            onSurface = Color(0xFF000000)
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        shapes = Shapes(),
        content = content
    )
}

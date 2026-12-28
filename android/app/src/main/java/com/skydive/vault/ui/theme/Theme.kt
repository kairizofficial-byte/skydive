package com.skydive.vault.ui.theme

import android.content.Context
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightOnPrimary = Color(0xFFFFFFFF)
private val LightPrimaryContainer = Color(0xFFE3F2FD)

private val DarkOnPrimary = Color(0xFFFFFFFF)
private val DarkPrimaryContainer = Color(0xFF1A237E)

private val LightOnSecondary = Color(0xFFFFFFFF)
private val LightSecondaryContainer = Color(0xFFE9ECEF)

private val DarkOnSecondary = Color(0xFF121212)
private val DarkSecondaryContainer = Color(0xFF263238)

private val LightError = Color(0xFFB00020)
private val LightOnError = Color(0xFFFFFFFF)
private val LightErrorContainer = Color(0xFFF8D0D7)

private val DarkError = Color(0xFFF44337)
private val DarkOnError = Color(0xFFFFFFFF)
private val DarkErrorContainer = Color(0xFFB00020)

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
            primary = DesignTokens.DarkPalette.Primary,
            onPrimary = DesignTokens.DarkPalette.OnPrimary,
            primaryContainer = DesignTokens.DarkPalette.PrimaryContainer,
            secondary = DesignTokens.DarkPalette.Secondary,
            onSecondary = DesignTokens.DarkPalette.OnSecondary,
            secondaryContainer = DesignTokens.DarkPalette.SecondaryContainer,
            error = DesignTokens.DarkPalette.Error,
            onError = DesignTokens.DarkPalette.OnError,
            errorContainer = DesignTokens.DarkPalette.ErrorContainer,
            background = DesignTokens.DarkPalette.Background,
            surface = DesignTokens.DarkPalette.Surface,
            onBackground = DesignTokens.DarkPalette.OnBackground,
            onSurface = DesignTokens.DarkPalette.OnSurface,
            outline = DesignTokens.DarkPalette.Outline
        )
        else -> lightColorScheme(
            primary = Color(0xFF0F4C81),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFE3F2FD),
            secondary = Color(0xFF495057),
            onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFE9ECEF),
            error = LightError,
            onError = LightOnError,
            errorContainer = LightErrorContainer,
            background = Color(0xFFF5F5F5),
            surface = Color(0xFFFFFFFF),
            onBackground = Color(0xFF000000),
            onSurface = Color(0xFF000000),
            outline = Color(0xFFBDBDBD)
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        shapes = AppShapes,
        content = content
    )
}
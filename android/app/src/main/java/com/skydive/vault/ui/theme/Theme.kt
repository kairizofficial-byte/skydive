package com.skydive.vault.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

@Composable
fun SkyDiveTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = DesignTokens.DarkPalette.Primary,
            onPrimary = DesignTokens.DarkPalette.OnPrimary,
            primaryContainer = DesignTokens.DarkPalette.PrimaryContainer,
            secondary = DesignTokens.DarkPalette.Secondary,
            onSecondary = DesignTokens.DarkPalette.OnSecondary,
            secondaryContainer = DesignTokens.DarkPalette.SecondaryContainer,
            tertiary = DesignTokens.DarkPalette.Tertiary,
            error = DesignTokens.DarkPalette.Error,
            onError = DesignTokens.DarkPalette.OnError,
            errorContainer = DesignTokens.DarkPalette.ErrorContainer,
            background = DesignTokens.DarkPalette.Background,
            surface = DesignTokens.DarkPalette.Surface,
            onBackground = DesignTokens.DarkPalette.OnBackground,
            onSurface = DesignTokens.DarkPalette.OnSurface,
            outline = DesignTokens.DarkPalette.Outline
        ),
        shapes = AppShapes,
        content = content
    )
}


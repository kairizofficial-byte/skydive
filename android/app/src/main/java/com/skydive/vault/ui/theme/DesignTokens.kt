package com.skydive.vault.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

object DesignTokens {
    // Spacing
    val SpacingXs: Dp = 4.dp
    val SpacingSm: Dp = 8.dp
    val SpacingMd: Dp = 12.dp
    val SpacingLg: Dp = 16.dp
    val SpacingXl: Dp = 24.dp
    val SpacingXxl: Dp = 32.dp

    // Border radius
    val RadiusSm: Dp = 8.dp
    val RadiusMd: Dp = 12.dp
    val RadiusLg: Dp = 16.dp
    val RadiusRound: Dp = 50.dp

    // Elevation
    val ElevationLow: Dp = 2.dp
    val ElevationMedium: Dp = 8.dp
    val ElevationHigh: Dp = 16.dp

    // Animation durations
    val DurationFast: Long = 150L
    val DurationMedium: Long = 300L
    val DurationSlow: Long = 500L

    // Dark theme palette
    object DarkPalette {
        val Background = Color(0xFF0A0A0A)
        val Surface = Color(0xFF121212)
        val SurfaceVariant = Color(0xFF1E1E1E)
        val Primary = Color(0xFF6200EE)
        val PrimaryContainer = Color(0xFF3700B3)
        val Secondary = Color(0xFF03DAC6)
        val SecondaryContainer = Color(0xFF263238)
        val Tertiary = Color(0xFFE8DEFF)
        val Error = Color(0xFFF44337)
        val OnError = Color(0xFFFFFFFF)
        val ErrorContainer = Color(0xFFB00020)
        val OnPrimary = Color(0xFFFFFFFF)
        val OnSurface = Color(0xFFFFFFFF)
        val OnBackground = Color(0xFFFFFFFF)
        val Outline = Color(0xFF555555)
        val OnSecondary = Color(0xFFFFFFFF)
        val Overlay = Color(0x80FFFFFF)
    }

    // Glassmorphism colors
    object Glass {
        val Tint = Color(0x33FFFFFF)
        val Blur = 16f
        val Border = Color(0x26FFFFFF)
    }

    // Orb animation colors
    object OrbColors {
        val Idle = Color(0xFF6200EE)
        val Listening = Color(0xFF6200EE)
        val Thinking = Color(0xFFFFC107)
        val Acting = Color(0xFF03DAC6)
    }

    // AI Modes
    object Modes {
        val FreeKey = Color(0xFF6200EE)
        val LinkPC = Color(0xFF03DAC6)
        val Offline = Color(0xFFFF9800)
    }

    // Status indicators
    object Status {
        val Active = Color(0xFF03DAC6)
        val Warning = Color(0xFFFFC107)
        val Danger = Color(0xFFF44337)
        val Success = Color(0xFF4CAF50)
    }
}
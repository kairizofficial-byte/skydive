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
    val RadiusXl: Dp = 24.dp
    val RadiusPill: Dp = 50.dp

    // Elevation
    val ElevationLow: Dp = 2.dp
    val ElevationMedium: Dp = 8.dp
    val ElevationHigh: Dp = 16.dp

    // Animation durations (tween() takes Int millis)
    val DurationFast: Int = 150
    val DurationMedium: Int = 300
    val DurationSlow: Int = 500

    // Dark ambient palette (sky HUD)
    object DarkPalette {
        val Background = Color(0xFF05070A)
        val AmbientGlow = Color(0xFF0D1B2A)
        val Surface = Color(0xFF0B1118)
        val SurfaceVariant = Color(0xFF131C26)
        val Primary = Color(0xFF38BDF8)
        val PrimaryContainer = Color(0xFF0C4A6E)
        val Secondary = Color(0xFF22D3EE)
        val SecondaryContainer = Color(0xFF155E75)
        val Tertiary = Color(0xFF10B981)
        val Error = Color(0xFFF44337)
        val OnError = Color(0xFFFFFFFF)
        val ErrorContainer = Color(0xFF7F1D1D)
        val OnPrimary = Color(0xFF05070A)
        val OnSurface = Color(0xFFF1F5F9)
        val OnBackground = Color(0xFFF1F5F9)
        val Outline = Color(0x1F94A3B8)
        val OnSecondary = Color(0xFF05070A)
        val Overlay = Color(0x99FFFFFF)
    }

    // Glassmorphism recipe (liquid glass on dark)
    object Glass {
        val Fill = Color.White.copy(alpha = 0.06f)
        val FillStrong = Color.White.copy(alpha = 0.08f)
        val Border = Color.White.copy(alpha = 0.12f)
        val BorderStrong = Color.White.copy(alpha = 0.14f)
        val Radius = 24.dp
    }

    // Orb state colors
    object OrbColors {
        val Idle = Color(0xFF64748B)
        val Listening = Color(0xFF38BDF8)
        val Thinking = Color(0xFF22D3EE)
        val Acting = Color(0xFF10B981)
    }

    // AI mode colors (mode chip dot)
    object Modes {
        val FreeKey = Color(0xFF38BDF8)
        val LinkPC = Color(0xFF10B981)
        val Offline = Color(0xFF64748B)
    }

    // Status indicators
    object Status {
        val Active = Color(0xFF38BDF8)
        val Warning = Color(0xFFFBBF24)
        val Danger = Color(0xFFF44337)
        val Success = Color(0xFF10B981)
    }

    // Text hierarchy on dark glass
    object Text {
        val Primary = Color(0xFFF1F5F9)
        val Secondary = Color.White.copy(alpha = 0.64f)
        val Tertiary = Color.White.copy(alpha = 0.42f)
    }
}

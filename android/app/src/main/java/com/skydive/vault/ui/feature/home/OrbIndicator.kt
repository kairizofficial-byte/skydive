package com.skydive.vault.ui.feature.home

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.skydive.vault.ui.theme.DesignTokens

@Composable
fun OrbIndicator(
    state: ListeningState,
    modifier: Modifier = Modifier,
    orbSize: Dp = 80.dp
) {
    val color = when (state) {
        ListeningState.Idle -> DesignTokens.OrbColors.Idle
        ListeningState.Listening -> DesignTokens.OrbColors.Listening
        ListeningState.Thinking -> DesignTokens.OrbColors.Thinking
        ListeningState.Acting -> DesignTokens.OrbColors.Acting
    }

    val isActive = state != ListeningState.Idle

    val infiniteTransition = rememberInfiniteTransition(label = "orbPulse")

    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = if (isActive) 1.08f else 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    val glowPulse by infiniteTransition.animateFloat(
        initialValue = 0.2f,
        targetValue = if (isActive) 0.5f else 0.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowPulse"
    )

    val baseAlpha by animateFloatAsState(
        targetValue = when (state) {
            ListeningState.Idle -> 0.6f
            ListeningState.Listening -> 0.8f
            else -> 1.0f
        },
        animationSpec = tween(300),
        label = "baseAlpha"
    )

    Box(
        modifier = modifier.size(orbSize),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(orbSize)) {
            val center = Offset(size.width / 2, size.height / 2)
            val radius = (size.minDimension / 2) * 0.9f

            if (isActive) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            color.copy(alpha = glowPulse * 0.4f),
                            Color.Transparent
                        ),
                        center = center,
                        radius = radius * 1.6f
                    ),
                    radius = radius * 1.6f,
                    center = center
                )
            }

            drawCircle(
                color = color.copy(alpha = baseAlpha),
                radius = radius * pulseScale,
                center = center
            )

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.3f),
                        Color.Transparent
                    ),
                    center = center.copy(y = center.y - radius * 0.4f),
                    radius = radius * 0.9f
                ),
                radius = radius * pulseScale,
                center = center
            )
        }
    }
}

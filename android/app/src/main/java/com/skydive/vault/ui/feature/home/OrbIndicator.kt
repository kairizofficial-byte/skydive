package com.skydive.vault.ui.feature.home

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.ShadingStyle
import androidx.compose.ui.unit.dp
import com.skydive.vault.ui.theme.DesignTokens

@Composable
fun OrbIndicator(
    state: ListeningState,
    modifier: Modifier = Modifier,
    size: androidx.compose.ui.unit.Dp = 80.dp
) {
    val color = when (state) {
        ListeningState.Idle -> DesignTokens.OrbColors.Idle
        ListeningState.Listening -> DesignTokens.OrbColors.Listening
        ListeningState.Thinking -> DesignTokens.OrbColors.Thinking
        ListeningState.Acting -> DesignTokens.OrbColors.Acting
    }

    val pulseScale by animateFloatAsState(
        targetValue = when (state) {
            ListeningState.Idle -> 1.0f
            else -> 1.0f + 0.1f * (1 - kotlin.math.cos(kotlin.math.PI * (System.currentTimeMillis() % 1000) / 500f))
        },
        animationSpec = infiniteAnimatable()
    }

    val alpha by animateFloatAsState(
        targetValue = when (state) {
            ListeningState.Idle -> 0.6f
            ListeningState.Listening -> 0.8f
            else -> 1.0f
        },
        animationSpec = tween(300)
    )

    val glowAlpha by animateFloatAsState(
        targetValue = when (state) {
            ListeningState.Idle -> 0.2f
            else -> 0.5f
        },
        animationSpec = infiniteVibrationalTransition(color, state)
    )

    Box(
        modifier = modifier
            .size(size)
            .scale(pulseScale)
    ) {
        Canvas(modifier = Modifier.size(size)) {
            val centerX = size.width / 2
            val centerY = size.height / 2
            val radius = (size.width / 2) * 0.9f

            drawCircle(
                color = color.copy(alpha = alpha),
                radius = radius,
                center = androidx.compose.ui.Offset(centerX, centerY)
            )

            if (state != ListeningState.Idle) {
                drawCircle(
                    color = color.copy(alpha = glowAlpha),
                    radius = radius * 1.3f,
                    center = androidx.compose.ui.Offset(centerX, centerY),
                    shadeStyle = ShadingStyle.radialGradient(
                        colors = listOf(color.copy(alpha = glowAlpha), Color.Transparent)
                    )
                )
            }
        }
    }
}

@Composable
fun infiniteVibrationalTransition(color: Color, state: ListeningState): Float {
    val infiniteTransition = rememberInfiniteTransition()
    return infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    ).value
}
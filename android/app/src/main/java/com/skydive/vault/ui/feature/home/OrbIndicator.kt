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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.skydive.vault.ui.theme.DesignTokens
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun OrbIndicator(
    state: ListeningState,
    modifier: Modifier = Modifier,
    orbSize: Dp = 200.dp
) {
    val accent = when (state) {
        ListeningState.Idle -> DesignTokens.OrbColors.Idle
        ListeningState.Listening -> DesignTokens.OrbColors.Listening
        ListeningState.Thinking -> DesignTokens.OrbColors.Thinking
        ListeningState.Acting -> DesignTokens.OrbColors.Acting
    }

    val core = when (state) {
        ListeningState.Idle -> DesignTokens.OrbColors.Idle
        else -> DesignTokens.OrbColors.Thinking
    }

    val isActive = state != ListeningState.Idle
    val isFast = state == ListeningState.Thinking || state == ListeningState.Acting
    val isWaving = state == ListeningState.Listening || state == ListeningState.Acting

    // Constant-speed base rotation: never restarts, so state changes never jump.
    val baseTransition = rememberInfiniteTransition(label = "orbBase")
    val baseAngle by baseTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(6000, easing = LinearEasing)),
        label = "baseAngle"
    )

    // Fast counter-rotation layer, faded in only for Thinking/Acting.
    val fastAngle by baseTransition.animateFloat(
        initialValue = 360f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(tween(1400, easing = LinearEasing)),
        label = "fastAngle"
    )
    val fastAlpha by animateFloatAsState(
        targetValue = if (isFast) 1f else 0f,
        animationSpec = tween(DesignTokens.DurationMedium),
        label = "fastAlpha"
    )

    // Waveform phase for Listening/Acting particle ticks.
    val wavePhase by baseTransition.animateFloat(
        initialValue = 0f,
        targetValue = 2f * PI.toFloat(),
        animationSpec = infiniteRepeatable(tween(1800, easing = LinearEasing)),
        label = "wavePhase"
    )
    val waveAlpha by animateFloatAsState(
        targetValue = if (isWaving) 1f else 0f,
        animationSpec = tween(DesignTokens.DurationMedium),
        label = "waveAlpha"
    )

    // Breathing pulse only while active; Idle sits calm.
    val breathe by baseTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            tween(if (isFast) 900 else 2000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "breathe"
    )
    val breatheAmount = if (isActive) breathe else 0f

    val sphereAlpha by animateFloatAsState(
        targetValue = if (isActive) 1f else 0.55f,
        animationSpec = tween(DesignTokens.DurationMedium),
        label = "sphereAlpha"
    )

    Box(modifier = modifier.size(orbSize), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.size(orbSize)) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val radius = size.minDimension / 2f
            val ringWidth = 1.5.dp.toPx()

            // Layer 1a: outer halo ring, slow sweep with a gap.
            rotate(degrees = baseAngle, pivot = center) {
                drawArc(
                    brush = Brush.sweepGradient(
                        colors = listOf(
                            accent.copy(alpha = 0.55f),
                            accent.copy(alpha = 0.08f),
                            Color.Transparent,
                            accent.copy(alpha = 0.35f)
                        ),
                        center = center
                    ),
                    startAngle = 0f,
                    sweepAngle = 300f,
                    useCenter = false,
                    topLeft = Offset(center.x - radius * 0.92f, center.y - radius * 0.92f),
                    size = androidx.compose.ui.geometry.Size(radius * 1.84f, radius * 1.84f),
                    style = Stroke(width = ringWidth, cap = StrokeCap.Round)
                )
            }

            // Layer 1b: second halo, opposite direction, tighter radius.
            rotate(degrees = -baseAngle * 1.6f, pivot = center) {
                drawArc(
                    brush = Brush.sweepGradient(
                        colors = listOf(
                            Color.Transparent,
                            accent.copy(alpha = 0.30f),
                            Color.Transparent
                        ),
                        center = center
                    ),
                    startAngle = 120f,
                    sweepAngle = 220f,
                    useCenter = false,
                    topLeft = Offset(center.x - radius * 0.80f, center.y - radius * 0.80f),
                    size = androidx.compose.ui.geometry.Size(radius * 1.60f, radius * 1.60f),
                    style = Stroke(width = ringWidth, cap = StrokeCap.Round)
                )
            }

            // Layer 1c: fast HUD ring for Thinking/Acting, faded in.
            if (fastAlpha > 0.01f) {
                rotate(degrees = fastAngle, pivot = center) {
                    repeat(3) { tick ->
                        drawArc(
                            color = core.copy(alpha = 0.65f * fastAlpha),
                            startAngle = tick * 120f,
                            sweepAngle = 42f,
                            useCenter = false,
                            topLeft = Offset(center.x - radius * 0.68f, center.y - radius * 0.68f),
                            size = androidx.compose.ui.geometry.Size(radius * 1.36f, radius * 1.36f),
                            style = Stroke(width = 2.5f * ringWidth, cap = StrokeCap.Round)
                        )
                    }
                }
            }

            // Layer 3: reactive waveform particle ticks (Listening/Acting).
            if (waveAlpha > 0.01f) {
                val tickCount = 28
                val tickRadius = radius * 1.06f
                for (i in 0 until tickCount) {
                    val angle = (2.0 * PI * i / tickCount) + wavePhase
                    val wobble = (sin(angle * 3f) * 0.5f + 0.5f).toFloat()
                    val inner = tickRadius + 2.dp.toPx()
                    val outer = inner + (4.dp.toPx() + 10.dp.toPx() * wobble) * (0.4f + 0.6f * waveAlpha)
                    drawLine(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                accent.copy(alpha = 0.10f),
                                accent.copy(alpha = 0.70f * wobble * waveAlpha)
                            ),
                            start = Offset(
                                center.x + inner * cos(angle).toFloat(),
                                center.y + inner * sin(angle).toFloat()
                            ),
                            end = Offset(
                                center.x + outer * cos(angle).toFloat(),
                                center.y + outer * sin(angle).toFloat()
                            )
                        ),
                        start = Offset(
                            center.x + inner * cos(angle).toFloat(),
                            center.y + inner * sin(angle).toFloat()
                        ),
                        end = Offset(
                            center.x + outer * cos(angle).toFloat(),
                            center.y + outer * sin(angle).toFloat()
                        ),
                        strokeWidth = 2.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }
            }

            // Layer 2: glowing glass sphere with volume.
            val sphereRadius = radius * 0.56f * (1f + 0.035f * breatheAmount)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        core.copy(alpha = 0.85f * sphereAlpha),
                        accent.copy(alpha = 0.45f * sphereAlpha),
                        accent.copy(alpha = 0.16f * sphereAlpha),
                        Color.Transparent
                    ),
                    center = center,
                    radius = sphereRadius * 1.25f
                ),
                radius = sphereRadius * 1.25f,
                center = center
            )

            // Specular highlight, top-left, gives the sphere depth.
            val specCenter = center.copy(
                x = center.x - sphereRadius * 0.38f,
                y = center.y - sphereRadius * 0.42f
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.55f * sphereAlpha),
                        Color.White.copy(alpha = 0.06f * sphereAlpha),
                        Color.Transparent
                    ),
                    center = specCenter,
                    radius = sphereRadius * 0.55f
                ),
                radius = sphereRadius * 0.55f,
                center = specCenter
            )

            // Rim light to seat the sphere against the halo rings.
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color.Transparent,
                        accent.copy(alpha = 0.35f * sphereAlpha)
                    ),
                    center = center,
                    radius = sphereRadius * 1.02f
                ),
                radius = sphereRadius * 1.02f,
                center = center,
                style = Stroke(width = ringWidth)
            )
        }
    }
}

package com.skydive.vault.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Frosted dark-glass recipe shared by every HUD surface:
 * fill White 6%, 1dp border, rounded corners.
 */
fun Modifier.glassSurface(
    radius: Dp = DesignTokens.Glass.Radius,
    fill: Color = DesignTokens.Glass.Fill,
    border: Color = DesignTokens.Glass.Border
): Modifier = this
    .clip(RoundedCornerShape(radius))
    .background(fill)
    .border(
        width = 1.dp,
        color = border,
        shape = RoundedCornerShape(radius)
    )

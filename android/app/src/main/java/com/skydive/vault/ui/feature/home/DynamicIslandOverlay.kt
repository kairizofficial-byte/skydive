package com.skydive.vault.ui.feature.home

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.skydive.vault.ui.theme.DesignTokens
import com.skydive.vault.ui.theme.glassSurface

@Composable
fun DynamicIslandOverlay(
    isVisible: Boolean,
    state: ListeningState,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (!isVisible) return

    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .statusBarsPadding()
            .padding(top = 96.dp)
    ) {
        Row(
            modifier = Modifier
                .glassSurface(
                    radius = DesignTokens.RadiusPill,
                    fill = DesignTokens.Glass.FillStrong,
                    border = DesignTokens.Glass.BorderStrong
                )
                .animateContentSize(animationSpec = tween(DesignTokens.DurationMedium))
                .padding(horizontal = 14.dp, vertical = 8.dp)
                .height(if (expanded) 64.dp else 32.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                Modifier
                    .size(8.dp)
                    .background(stateColor(state), RoundedCornerShape(4.dp))
            )
            Text(
                text = if (expanded) "SkyDive Live — ${stateLabel(state)}" else stateLabel(state),
                style = if (expanded) {
                    MaterialTheme.typography.bodyMedium
                } else {
                    MaterialTheme.typography.labelMedium
                },
                fontWeight = FontWeight.SemiBold,
                color = DesignTokens.Text.Primary
            )

            if (expanded) {
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Tap ● to stop",
                    style = MaterialTheme.typography.bodySmall,
                    color = DesignTokens.Text.Tertiary
                )
            }

            IconButton(onClick = { if (expanded) onClose() else expanded = true }, modifier = Modifier.size(24.dp)) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = if (expanded) "Close overlay" else "Expand",
                    tint = DesignTokens.Text.Secondary,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}

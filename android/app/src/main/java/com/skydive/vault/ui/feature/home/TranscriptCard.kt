package com.skydive.vault.ui.feature.home

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.skydive.vault.ui.theme.DesignTokens
import com.skydive.vault.ui.theme.glassSurface

@Composable
fun TranscriptCard(
    state: ListeningState,
    transcript: String
) {
    if (state == ListeningState.Idle && transcript.isEmpty()) return

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .glassSurface(
                radius = DesignTokens.Glass.Radius,
                fill = DesignTokens.Glass.FillStrong,
                border = DesignTokens.Glass.BorderStrong
            )
            .animateContentSize(animationSpec = tween(DesignTokens.DurationMedium))
            .padding(horizontal = 18.dp, vertical = 14.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                Modifier
                    .size(8.dp)
                    .background(stateColor(state), RoundedCornerShape(4.dp))
            )
            Text(
                text = stateLabel(state),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = DesignTokens.Text.Secondary
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = transcript.ifEmpty { "…" },
            style = MaterialTheme.typography.bodyMedium,
            color = DesignTokens.Text.Primary,
            maxLines = 3
        )
    }
}

fun stateColor(state: ListeningState): Color = when (state) {
    ListeningState.Idle -> DesignTokens.OrbColors.Idle
    ListeningState.Listening -> DesignTokens.OrbColors.Listening
    ListeningState.Thinking -> DesignTokens.OrbColors.Thinking
    ListeningState.Acting -> DesignTokens.OrbColors.Acting
}

fun stateLabel(state: ListeningState): String = when (state) {
    ListeningState.Idle -> "Ready"
    ListeningState.Listening -> "Listening…"
    ListeningState.Thinking -> "Thinking…"
    ListeningState.Acting -> "Acting…"
}

package com.skydive.vault.ui.feature.home

import androidx.compose.animation.core.animateContentSize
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
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun TranscriptCard(
    state: ListeningState,
    transcript: String
) {
    if (state == ListeningState.Idle && transcript.isEmpty()) return

    val showCard = state != ListeningState.Idle || transcript.isNotEmpty()

    if (!showCard) return

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.9f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    Modifier.size(8.dp).background(getStateColor(state), RoundedCornerShape(4.dp))
                )
                Text(
                    text = getStateLabel(state),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = transcript.ifEmpty { "..." },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 3
            )
        }
    }
}

@Composable
fun ListeningIndicator(
    state: ListeningState
) {
    val color = getStateColor(state)
    val size = when (state) {
        ListeningState.Idle -> 8.dp
        ListeningState.Listening -> 12.dp
        ListeningState.Thinking -> 10.dp
        ListeningState.Acting -> 14.dp
    }

    Box(
        Modifier
            .size(size)
            .clip(RoundedCornerShape(4.dp))
            .background(color)
    )
}

private fun getStateLabel(state: ListeningState): String {
    return when (state) {
        ListeningState.Idle -> "Idle"
        ListeningState.Listening -> "Listening"
        ListeningState.Thinking -> "Thinking"
        ListeningState.Acting -> "Acting"
    }
}

private fun getStateColor(state: ListeningState): Color {
    return when (state) {
        ListeningState.Idle -> Color(0xFF6200EE)
        ListeningState.Listening -> Color(0xFF03DAC6)
        ListeningState.Thinking -> Color(0xFFFFC107)
        ListeningState.Acting -> Color(0xFF4CAF50)
    }
}
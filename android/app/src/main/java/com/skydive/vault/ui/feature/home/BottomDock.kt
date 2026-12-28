package com.skydive.vault.ui.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.GpsFixed
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.skydive.vault.ui.feature.home.HomeUiState
import com.skydive.vault.ui.theme.DesignTokens
import com.skydive.vault.ui.theme.glassSurface

@Composable
fun BottomDock(
    uiState: HomeUiState,
    onMicClick: () -> Unit,
    onChatClick: () -> Unit,
    onPilotClick: () -> Unit,
    onCameraClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .glassSurface(radius = DesignTokens.RadiusPill, fill = DesignTokens.Glass.FillStrong)
            .padding(horizontal = 18.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        DockAction(icon = Icons.Default.PhotoCamera, label = "Camera", onClick = onCameraClick)
        MicButton(isActive = uiState.listeningState != ListeningState.Idle, onClick = onMicClick)
        DockAction(icon = Icons.Default.ChatBubbleOutline, label = "Chat", onClick = onChatClick)
        DockAction(icon = Icons.Default.GpsFixed, label = "Pilot", onClick = onPilotClick)
    }
}

@Composable
private fun DockAction(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    IconButton(onClick = onClick, modifier = Modifier.size(44.dp)) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = DesignTokens.Text.Secondary,
            modifier = Modifier.size(22.dp)
        )
    }
}

@Composable
private fun MicButton(
    isActive: Boolean,
    onClick: () -> Unit
) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(56.dp)
            .background(
                color = if (isActive) DesignTokens.DarkPalette.Secondary else DesignTokens.DarkPalette.Primary,
                shape = CircleShape
            )
    ) {
        Icon(
            imageVector = Icons.Default.Mic,
            contentDescription = "Microphone",
            tint = DesignTokens.DarkPalette.OnPrimary,
            modifier = Modifier.size(26.dp)
        )
    }
}

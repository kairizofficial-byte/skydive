package com.skydive.vault.ui.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.skydive.vault.ui.feature.home.HomeUiState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Crosshairs

@Composable
fun BottomDock(
    uiState: HomeUiState,
    onMicClick: () -> Unit,
    onChatClick: () -> Unit,
    onCrosshairClick: () -> Unit,
    onCameraClick: () -> Unit
) {
    val glassBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0x33FFFFFF),
            Color(0x1AFFFFFF)
        )
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp),
        color = Color.Transparent
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(glassBrush)
                .clip(RoundedCornerShape(24.dp))
                .height(64.dp)
                .padding(horizontal = 32.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                DockButton(onClick = onCameraClick, icon = Icons.Default.Camera)

                DockButton(onClick = onMicClick, icon = Icons.Default.Mic)

                DockButton(onClick = onChatClick, icon = Icons.Default.Chat)

                DockButton(onClick = onCrosshairClick, icon = Icons.Default.Crosshairs)
            }
        }
    }
}

@Composable
fun DockButton(onClick: () -> Unit, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    IconButton(
        onClick = onClick,
        modifier = Modifier.size(48.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(28.dp)
        )
    }
}
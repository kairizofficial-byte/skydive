package com.skydive.vault.ui.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.skydive.vault.ui.theme.DesignTokens
import com.skydive.vault.ui.theme.glassSurface

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(),
    onSettingsClick: () -> Unit = {},
    onNavToRoutines: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DesignTokens.DarkPalette.Background)
    ) {
        // Ambient radial glow behind the orb
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .size(360.dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            DesignTokens.DarkPalette.AmbientGlow.copy(alpha = 0.85f),
                            Color.Transparent
                        )
                    )
                )
        )

        TopBar(
            mode = uiState.mode,
            state = uiState.listeningState,
            onModeSelect = { viewModel.setMode(it) },
            onSettingsClick = onSettingsClick,
            onRoutinesClick = onNavToRoutines,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 20.dp)
        )

        HeroSection(
            state = uiState.listeningState,
            isOverlayEnabled = uiState.isOverlayEnabled,
            onOrbTap = { viewModel.cycleState() },
            onToggleOverlay = { viewModel.toggleOverlay(!uiState.isOverlayEnabled) },
            modifier = Modifier.align(Alignment.Center)
        )

        BottomSection(
            uiState = uiState,
            onMicClick = { viewModel.cycleState() },
            onChatClick = { viewModel.toggleOverlay(!uiState.isOverlayEnabled) },
            onPilotClick = onNavToRoutines,
            onCameraClick = { viewModel.toggleOverlay(!uiState.isOverlayEnabled) },
            modifier = Modifier.align(Alignment.BottomCenter)
        )

        if (uiState.isOverlayEnabled) {
            DynamicIslandOverlay(
                isVisible = true,
                state = uiState.listeningState,
                onClose = { viewModel.toggleOverlay(false) },
                modifier = Modifier.align(Alignment.TopCenter)
            )
        }
    }
}

@Composable
private fun TopBar(
    mode: AiMode,
    state: ListeningState,
    onModeSelect: (AiMode) -> Unit,
    onSettingsClick: () -> Unit,
    onRoutinesClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            GlassCircleButton(icon = Icons.Default.List, label = "Routines", onClick = onRoutinesClick)
            Spacer(modifier = Modifier.width(16.dp))
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "SkyDive",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = DesignTokens.Text.Primary
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = stateLabel(state),
                    style = MaterialTheme.typography.labelSmall,
                    color = DesignTokens.Text.Secondary
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            GlassCircleButton(icon = Icons.Default.Settings, label = "Settings", onClick = onSettingsClick)
        }

        Spacer(modifier = Modifier.height(14.dp))

        ModeChip(mode = mode, onModeSelect = onModeSelect)
    }
}

@Composable
private fun GlassCircleButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit
) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(40.dp)
            .glassSurface(radius = 50.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = DesignTokens.Text.Primary,
            modifier = Modifier.size(18.dp)
        )
    }
}

@Composable
private fun ModeChip(
    mode: AiMode,
    onModeSelect: (AiMode) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val dotColor = when (mode) {
        AiMode.FREE_KEY -> DesignTokens.Modes.FreeKey
        AiMode.LINK_PC -> DesignTokens.Modes.LinkPC
        AiMode.OFFLINE -> DesignTokens.Modes.Offline
    }

    Box {
        Row(
            modifier = Modifier
                .glassSurface(radius = DesignTokens.RadiusPill)
                .clickable { expanded = true }
                .padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier
                    .size(7.dp)
                    .background(dotColor, CircleShape)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = mode.displayName,
                style = MaterialTheme.typography.labelMedium,
                color = DesignTokens.Text.Primary
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = DesignTokens.DarkPalette.Surface
        ) {
            AiMode.entries.forEach { m ->
                DropdownMenuItem(
                    onClick = {
                        onModeSelect(m)
                        expanded = false
                    },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                Modifier
                                    .size(7.dp)
                                    .background(
                                        when (m) {
                                            AiMode.FREE_KEY -> DesignTokens.Modes.FreeKey
                                            AiMode.LINK_PC -> DesignTokens.Modes.LinkPC
                                            AiMode.OFFLINE -> DesignTokens.Modes.Offline
                                        },
                                        CircleShape
                                    )
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = m.displayName,
                                color = DesignTokens.Text.Primary
                            )
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun HeroSection(
    state: ListeningState,
    isOverlayEnabled: Boolean,
    onOrbTap: () -> Unit,
    onToggleOverlay: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(220.dp)
                .pointerInput(Unit) { detectTapGestures { onOrbTap() } },
            contentAlignment = Alignment.Center
        ) {
            OrbIndicator(state = state, orbSize = 220.dp)
        }

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = if (state == ListeningState.Idle) "Tap orb to talk" else stateLabel(state),
            style = MaterialTheme.typography.titleSmall,
            color = if (state == ListeningState.Idle) DesignTokens.Text.Secondary else DesignTokens.Text.Primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .glassSurface(radius = DesignTokens.RadiusPill)
                .clickable { onToggleOverlay() }
                .padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isOverlayEnabled) "Hide Island" else "Preview Island",
                style = MaterialTheme.typography.labelMedium,
                color = DesignTokens.Text.Secondary
            )
        }
    }
}

@Composable
private fun BottomSection(
    uiState: HomeUiState,
    onMicClick: () -> Unit,
    onChatClick: () -> Unit,
    onPilotClick: () -> Unit,
    onCameraClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TranscriptCard(state = uiState.listeningState, transcript = uiState.transcript)

        Spacer(modifier = Modifier.height(12.dp))

        BottomDock(
            uiState = uiState,
            onMicClick = onMicClick,
            onChatClick = onChatClick,
            onPilotClick = onPilotClick,
            onCameraClick = onCameraClick
        )
    }
}

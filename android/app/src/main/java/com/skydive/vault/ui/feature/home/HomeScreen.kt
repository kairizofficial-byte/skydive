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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Divider
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.skydive.vault.ui.feature.home.HomeUiState
import com.skydive.vault.ui.feature.home.AiMode
import com.skydive.vault.ui.feature.home.ListeningState
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(),
    onSettingsClick: () -> Unit = {},
    onNavToRoutines: () -> Unit = {},
    onNavToSettings: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "SkyDive",
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                },
                actions = {
                    IconButton(
                        onClick = { onSettingsClick() },
                        colors = IconButtonDefaults.textButtonColors(
                            containerColor = Color(0x33FFFFFF)
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Settings",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0x1AFFFFFF),
                    navigationIconColor = MaterialTheme.colorScheme.onSurface
                )
            )
        },
        content = { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF0A0A0A),
                                Color(0xFF0A0A0A),
                                Color(0xFF121212)
                            )
                        )
                    )
                    .padding(padding)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 32.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(48.dp))

                    ModeBadge(
                        mode = uiState.mode,
                        onModeClick = { viewModel.setMode(it) }
                    )

                    Spacer(modifier = Modifier.height(48.dp))

                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .pointerInput(Unit) {
                                detectTapGestures {
                                    scope.launch {
                                        viewModel.cycleState()
                                    }
                                }
                            }
                    ) {
                        OrbIndicator(state = uiState.listeningState, size = 120.dp)
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    TranscriptCard(
                        state = uiState.listeningState,
                        transcript = uiState.transcript
                    )

                    Spacer(modifier = Modifier.height(48.dp))
                }

                BottomDock(
                    uiState = uiState,
                    onMicClick = { /* TODO: Handle mic permission */ },
                    onChatClick = { /* TODO: Open chat */ },
                    onCrosshairClick = { /* TODO: Handle crosshair */ },
                    onCameraClick = { /* TODO: Handle camera */ }
                )

                if (uiState.isOverlayEnabled) {
                    DynamicIslandOverlay(
                        isVisible = uiState.isOverlayEnabled,
                        onClose = { viewModel.toggleOverlay(false) }
                    )
                }
            }
        }
    )
}

@Composable
fun ModeBadge(
    mode: AiMode,
    onModeClick: (AiMode) -> Unit
) {
    val modeColors = listOf(
        AiMode.FREE_KEY to Color(0xFF6200EE),
        AiMode.LINK_PC to Color(0xFF03DAC6),
        AiMode.OFFLINE to Color(0xFFFF9800)
    )

    var expanded by remember { mutableStateOf(false) }

    Box {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = modeColors.find { it.first == mode }?.second ?: Color(0xFF6200EE),
            modifier = Modifier.clickable { expanded = !expanded }
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = mode.displayName,
                    color = Color.White,
                    style = MaterialTheme.typography.labelLarge
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Link PC / Offline",
                    color = Color.White.copy(alpha = 0.9f),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            modeColors.forEach { (m, color) ->
                DropdownMenuItem(
                    onClick = {
                        onModeClick(m)
                        expanded = false
                    },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                Modifier
                                    .size(8.dp)
                                    .background(color, RoundedCornerShape(4.dp))
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(m.displayName)
                        }
                    }
                )
            }
        }
    }
}
package com.skydive.vault.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.skydive.vault.core.domain.FaithProfile
import com.skydive.vault.core.domain.RoutineProfile
import com.skydive.vault.ui.feature.home.AiMode
import com.skydive.vault.ui.theme.DesignTokens
import com.skydive.vault.ui.theme.glassSurface

private val AI_MODELS = listOf(
    "DeepSeek V4.1 Flash",
    "Gemini 3.5 Flash",
    "GPT-6.1 Terra",
    "Claude Opus 5.5"
)

@Composable
fun SettingsScreen(
    currentFaith: FaithProfile,
    currentRoutine: RoutineProfile,
    onFaithChanged: (FaithProfile) -> Unit,
    onRoutineChanged: (RoutineProfile) -> Unit,
    onOverlayToggled: (Boolean) -> Unit,
    overlayEnabled: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DesignTokens.DarkPalette.Background)
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Settings",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = DesignTokens.Text.Primary
            )
            IconButton(onClick = { /* close */ }) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close",
                    tint = DesignTokens.Text.Primary
                )
            }
        }

        HorizontalDivider(color = DesignTokens.Glass.Border, thickness = 1.dp)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                SectionLabel("AI Model")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(AI_MODELS) { model ->
                        ModelPresetChip(name = model)
                    }
                }
            }

            item {
                SectionLabel("API Key")
                ApiKeyCard()
            }

            item {
                Column {
                    SectionLabel("Faith Profile")
                    ModeSelector(
                        selectedProfile = currentFaith,
                        onSelected = onFaithChanged
                    )
                }
            }

            item {
                Column {
                    SectionLabel("Routine Profile")
                    RoutineSelector(
                        selectedRoutine = currentRoutine,
                        onSelected = onRoutineChanged
                    )
                }
            }

            item {
                Column {
                    SectionLabel("Dynamic Island")
                    DynamicIslandToggle(
                        enabled = overlayEnabled,
                        onToggled = onOverlayToggled
                    )
                }
            }

            item {
                Column {
                    SectionLabel("Vault")
                    Text(
                        text = "Encrypted password manager with biometric unlock — coming soon.",
                        style = MaterialTheme.typography.bodySmall,
                        color = DesignTokens.Text.Tertiary
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = DesignTokens.Text.Secondary,
        modifier = Modifier.padding(bottom = 10.dp)
    )
}

@Composable
private fun ModelPresetChip(name: String) {
    var selected by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .glassSurface(
                radius = DesignTokens.RadiusPill,
                fill = if (selected) DesignTokens.Glass.FillStrong else DesignTokens.Glass.Fill,
                border = if (selected) DesignTokens.DarkPalette.Primary else DesignTokens.Glass.Border
            )
            .clickable { selected = !selected }
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(6.dp)
                .background(
                    if (selected) DesignTokens.DarkPalette.Primary else DesignTokens.Text.Tertiary,
                    CircleShape
                )
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = name,
            style = MaterialTheme.typography.labelMedium,
            color = if (selected) DesignTokens.Text.Primary else DesignTokens.Text.Secondary
        )
    }
}

@Composable
private fun ApiKeyCard() {
    var keyInput by remember { mutableStateOf("") }
    var savedKey by remember { mutableStateOf<String?>(null) }
    var connectionMessage by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .glassSurface(
                radius = DesignTokens.Glass.Radius,
                fill = DesignTokens.Glass.FillStrong,
                border = DesignTokens.Glass.BorderStrong
            )
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.VpnKey,
                contentDescription = null,
                tint = DesignTokens.DarkPalette.Primary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = savedKey?.let { "Key active" } ?: "No key configured",
                style = MaterialTheme.typography.titleSmall,
                color = DesignTokens.Text.Primary
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = savedKey?.let { "Key ••••${savedKey!!.takeLast(4)}" }
                ?: "Bring your own key — stored locally on device.",
            style = MaterialTheme.typography.bodySmall,
            color = DesignTokens.Text.Tertiary
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = keyInput,
            onValueChange = { keyInput = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("sk-…", color = DesignTokens.Text.Tertiary) },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            shape = RoundedCornerShape(DesignTokens.RadiusMd),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = DesignTokens.DarkPalette.Primary,
                unfocusedBorderColor = DesignTokens.Glass.Border,
                focusedTextColor = DesignTokens.Text.Primary,
                unfocusedTextColor = DesignTokens.Text.Primary,
                cursorColor = DesignTokens.DarkPalette.Primary
            )
        )

        if (connectionMessage != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = connectionMessage!!,
                style = MaterialTheme.typography.bodySmall,
                color = DesignTokens.DarkPalette.Secondary
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = {
                    connectionMessage = if (keyInput.length >= 8) "Connection OK — mock" else "Key too short to test"
                },
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = DesignTokens.Text.Primary
                )
            ) {
                Text("Test Connection")
            }

            Button(
                onClick = {
                    if (keyInput.isNotBlank()) {
                        savedKey = keyInput
                        keyInput = ""
                        connectionMessage = null
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = DesignTokens.DarkPalette.Primary,
                    contentColor = DesignTokens.DarkPalette.OnPrimary
                )
            ) {
                Text(if (savedKey == null) "Save" else "Replace")
            }

            if (savedKey != null) {
                TextButton(onClick = {
                    savedKey = null
                    connectionMessage = null
                }) {
                    Text("Remove", color = DesignTokens.DarkPalette.Error)
                }
            }
        }
    }
}

@Composable
fun ModeSelector(
    selectedProfile: FaithProfile,
    onSelected: (FaithProfile) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    val options = listOf(
        FaithProfile.ISLAM to "Islam • Sholat & Adzan",
        FaithProfile.CHRISTIAN to "Christian • Minggu/Ibadat",
        FaithProfile.CATHOLIC to "Catholic • Raya/Sacraments",
        FaithProfile.HINDU to "Hindu • Puja & Festival",
        FaithProfile.BUDDHIST to "Buddhist • Meditasi",
        FaithProfile.CONFUCIAN to "Confucian • Nilai Ethika",
        FaithProfile.NEUTRAL_OFF to "Neutral • Tanpa Penekanan Agama"
    )

    Box {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .glassSurface(radius = DesignTokens.RadiusMd)
                .clickable { expanded = !expanded }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = selectedProfile.displayName,
                color = DesignTokens.Text.Primary,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        androidx.compose.material3.DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = DesignTokens.DarkPalette.Surface
        ) {
            options.forEach { (profile, label) ->
                androidx.compose.material3.DropdownMenuItem(
                    onClick = {
                        onSelected(profile)
                        expanded = false
                    },
                    text = {
                        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = DesignTokens.Text.Primary)
                    }
                )
            }
        }
    }
}

@Composable
fun RoutineSelector(
    selectedRoutine: RoutineProfile,
    onSelected: (RoutineProfile) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    val options = listOf(
        RoutineProfile.MORNING_PERSON to "Pagi — Bangun 6 pagi",
        RoutineProfile.STANDARD to "Standar — Bangun 7 pagi",
        RoutineProfile.NIGHT_OWL to "Malal — Bangun 9 pagi",
        RoutineProfile.RELAXED to "Relaksasi — Bangun 8 pagi",
        RoutineProfile.PRODUCTIVE to "Produktif — Bangun 6 pagi"
    )

    Box {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .glassSurface(radius = DesignTokens.RadiusMd)
                .clickable { expanded = !expanded }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = selectedRoutine.displayName,
                color = DesignTokens.Text.Primary,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        androidx.compose.material3.DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = DesignTokens.DarkPalette.Surface
        ) {
            options.forEach { (routine, label) ->
                androidx.compose.material3.DropdownMenuItem(
                    onClick = {
                        onSelected(routine)
                        expanded = false
                    },
                    text = {
                        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = DesignTokens.Text.Primary)
                    }
                )
            }
        }
    }
}

@Composable
fun DynamicIslandToggle(
    enabled: Boolean,
    onToggled: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Enable overlay preview",
            style = MaterialTheme.typography.bodyLarge,
            color = DesignTokens.Text.Primary
        )
        Switch(
            checked = enabled,
            onCheckedChange = onToggled,
            colors = SwitchDefaults.colors(
                checkedTrackColor = DesignTokens.DarkPalette.Primary,
                uncheckedTrackColor = DesignTokens.DarkPalette.SurfaceVariant,
                checkedThumbColor = DesignTokens.DarkPalette.OnPrimary
            )
        )
    }

    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = "Tap 'Preview Island' in Home to test the overlay",
        style = MaterialTheme.typography.bodySmall,
        color = DesignTokens.Text.Tertiary
    )
}

package com.skydive.vault.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.*
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.skydive.vault.core.domain.FaithProfile
import com.skydive.vault.core.domain.RoutineProfile
import com.skydive.vault.ui.feature.home.AiMode
import com.skydive.vault.ui.theme.DesignTokens

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    currentFaith: FaithProfile,
    currentRoutine: RoutineProfile,
    onFaithChanged: (FaithProfile) -> Unit,
    onRoutineChanged: (RoutineProfile) -> Unit,
    onOverlayToggled: (Boolean) -> Unit,
    overlayEnabled: Boolean
) {
    var expandedFaith by remember { mutableStateOf(false) }
    var expandedRoutine by remember { mutableStateOf(false) }

    val gradientBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF0A0A0A),
            Color(0xFF0A0A0A),
            Color(0xFF121212)
        )
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(gradientBrush)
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
                color = MaterialTheme.colorScheme.onSurface
            )
            IconButton(onClick = { /* close */ }) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close",
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Divider(color = Color(0x33FFFFFF), thickness = 1.dp)

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                Text(
                    text = "Faith Profile",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                ModeSelector(
                    selectedProfile = currentFaith,
                    onSelected = onFaithChanged
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Routine Profile",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                RoutineSelector(
                    selectedRoutine = currentRoutine,
                    onSelected = onRoutineChanged
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Dynamic Island",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                DynamicIslandToggle(
                    enabled = overlayEnabled,
                    onToggled = onOverlayToggled
                )

                Spacer(modifier = Modifier.height(24.dp))

                Divider(color = Color(0x33FFFFFF), thickness = 1.dp)

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Vault (Coming Soon)",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Encrypted password manager with biometric unlock",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                )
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
        Surface(
            shape = RoundedCornerShape(DesignTokens.RadiusMd),
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.clickable { expanded = !expanded }
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selectedProfile.displayName,
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { (profile, label) ->
                DropdownMenuItem(
                    onClick = {
                        onSelected(profile)
                        expanded = false
                    },
                    text = {
                        Text(text = label, style = MaterialTheme.typography.bodyMedium)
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
        Surface(
            shape = RoundedCornerShape(DesignTokens.RadiusMd),
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.clickable { expanded = !expanded }
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selectedRoutine.displayName,
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { (routine, label) ->
                DropdownMenuItem(
                    onClick = {
                        onSelected(routine)
                        expanded = false
                    },
                    text = {
                        Text(text = label, style = MaterialTheme.typography.bodyMedium)
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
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
            color = MaterialTheme.colorScheme.onSurface
        )
        Switch(
            checked = enabled,
            onCheckedChange = onToggled
        )
    }

    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = "Tap 'Preview Island' in Home to test the overlay",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}
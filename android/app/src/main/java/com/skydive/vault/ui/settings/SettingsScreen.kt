package com.skydive.vault.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.FilledButton
import androidx.compose.material3.icons.Icons
import androidx.compose.material3.icons.filled.Close
import androidx.compose.material3.icons.filled.Settings
import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.skydive.vault.core.domain.FaithProfile
import com.skydive.vault.core.domain.RoutineProfile

@Composable
fun SettingsScreen(
    currentFaith: FaithProfile,
    currentRoutine: RoutineProfile,
    onFaithChanged: (FaithProfile) -> Unit,
    onRoutineChanged: (RoutineProfile) -> Unit,
    onOverlayToggled: (Boolean) -> Unit,
    overlayEnabled: Boolean
) {
    var showingFaithDialog by remember { mutableStateOf(false) }
    var showingRoutineDialog by remember { mutableStateOf(false) }

    val faithOptions = listOf(
        FaithProfile.ISLAM to "Islam • Sholat & Adzan",
        FaithProfile.CHRISTIAN to "Christian • Minggu/Ibadat",
        FaithProfile.CATHOLIC to "Catholic • Raya/Sacraments",
        FaithProfile.HINDU to "Hindu • Puja & Festival",
        FaithProfile.BUDDHIST to "Buddhist • Meditasi",
        FaithProfile.CONFUCIAN to "Confucian • Nilai Ethika",
        FaithProfile.NEUTRAL_OFF to "Neutral • Tanpa Penekanan Agama"
    )

    val routineOptions = listOf(
        RoutineProfile.MORNING_PERSON to "Pagi — Bangun 6 pagi",
        RoutineProfile.STANDARD to "Standar — Bangun 7 pagi",
        RoutineProfile.NIGHT_OWL to "Malam — Bangun 9 pagi",
        RoutineProfile.RELAXED to "Relaksasi — Bangun 8 pagi",
        RoutineProfile.PRODUCTIVE to "Produktif — Bangun 6 pagi"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.colorScheme.inverseOnSurface
                    )
                )
            )
    ) {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )

        // Faith Profile Setting
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Agama/Kepercayaan", style = MaterialTheme.typography.titleMedium)
                        Text(currentFaith.displayName, style = MaterialTheme.typography.bodyMedium)
                    }
                    FilledButton(onClick = { showingFaithDialog = true }) {
                        Text("Ganti")
                    }
                }
            }
        }

        // Routine Profile Setting
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Rutinitas", style = MaterialTheme.typography.titleMedium)
                        Text(currentRoutine.displayName, style = MaterialTheme.typography.bodyMedium)
                    }
                    FilledButton(onClick = { showingRoutineDialog = true }) {
                        Text("Ganti")
                    }
                }
            }
        }

        // Dynamic Island Toggle
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Dynamic Island", style = MaterialTheme.typography.titleMedium)
                    Text("Tampilkan kapsul di sudut layar", style = MaterialTheme.typography.bodyMedium)
                }
                Switch(
                    checked = overlayEnabled,
                    onCheckedChange = onOverlayToggled
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Confirmation dialog for faith change
        if (showingFaithDialog) {
            AlertDialog(
                onDismissRequest = { showingFaithDialog = false },
                title = { Text("Pilih Agama/Kepercayaan") },
                text = {
                    Column {
                        faithOptions.map { (profile, label) ->
                            Text(
                                text = label,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onFaithChanged(profile)
                                        showingFaithDialog = false
                                    }
                                    .padding(16.dp)
                            )
                        }
                    }
                },
                confirmButton = {
                    FilledButton(onClick = { showingFaithDialog = false }) {
                        Text("Batal")
                    }
                }
            )
        }

        // Confirmation dialog for routine change
        if (showingRoutineDialog) {
            AlertDialog(
                onDismissRequest = { showingRoutineDialog = false },
                title = { Text("Pilih Rutinitas") },
                text = {
                    Column {
                        routineOptions.map { (profile, label) ->
                            Text(
                                text = label,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onRoutineChanged(profile)
                                        showingRoutineDialog = false
                                    }
                                    .padding(16.dp)
                            )
                        }
                    }
                },
                confirmButton = {
                    FilledButton(onClick = { showingRoutineDialog = false }) {
                        Text("Batal")
                    }
                }
            )
        }
    }
}

@Composable
fun AlertDialog(
    onDismissRequest: () -> Unit,
    title: @Composable () -> Unit,
    text: @Composable () -> Unit,
    confirmButton: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable(onClick = onDismissRequest)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                title()
                Spacer(modifier = Modifier.height(8.dp))
                text()
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    confirmButton()
                }
            }
        }
    }
}
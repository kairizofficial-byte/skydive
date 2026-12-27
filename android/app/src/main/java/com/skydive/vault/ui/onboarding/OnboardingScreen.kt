package com.skydive.vault.ui.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.FilledButton
import androidx.compose.material3.icons.Icons
import androidx.compose.material3.icons.filled.Close
import androidx.compose.material3.icons.filled.Check
import androidx.compose.material3.HorizontalLevelIndicator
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
fun OnboardingScreen(
    onFaithSelected: (FaithProfile) -> Unit,
    onRoutineSelected: (RoutineProfile) -> Unit,
    onComplete: () -> Unit
) {
    var selectedFaith by remember { mutableStateOf(FaithProfile.ISLAM) }
    var selectedRoutine by remember { mutableStateOf(RoutineProfile.STANDARD) }
    var currentStep by remember { mutableStateOf(0) }
    val totalSteps = 3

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

    val stepColors = listOf(
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.secondary,
        MaterialTheme.colorScheme.tertiary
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
        // Step indicator
        HorizontalLevelIndicator(
            level = (currentStep + 1).toFloat() / totalSteps,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )

        Text(
            text = "Langkah ${currentStep + 1} dari $totalSteps",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        when (currentStep) {
            0 -> FaithSelectionScreen(
                options = faithOptions,
                selected = selectedFaith,
                onSelect = { selectedFaith = it },
                onNext = {
                    onFaithSelected(selectedFaith)
                    currentStep = 1
                }
            )
            1 -> RoutineSelectionScreen(
                options = routineOptions,
                selected = selectedRoutine,
                onSelect = { selectedRoutine = it },
                onNext = {
                    onRoutineSelected(selectedRoutine)
                    currentStep = 2
                },
                onBack = { currentStep = 0 }
            )
            2 -> CompletionScreen(
                faith = selectedFaith,
                routine = selectedRoutine,
                onComplete = {
                    onComplete()
                }
            )
        }
    }
}

@Composable
fun FaithSelectionScreen(
    options: List<Pair<FaithProfile, String>>,
    selected: FaithProfile,
    onSelect: (FaithProfile) -> Unit,
    onNext: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        items(options) { (profile, label) ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .clickable { onSelect(profile) },
                colors = CardDefaults.cardColors(
                    containerColor = if (profile == selected)
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                    else MaterialTheme.colorScheme.surface
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = label, modifier = Modifier.weight(1f))
                    if (profile == selected) {
                        Icon(
                            imageVector = Icons.Filled.Check,
                            contentDescription = "Selected",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        item {
            FilledButton(
                onClick = { onSelect(selected); onNext() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Lanjutkan")
            }
        }
    }
}

@Composable
fun RoutineSelectionScreen(
    options: List<Pair<RoutineProfile, String>>,
    selected: RoutineProfile,
    onSelect: (RoutineProfile) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(options) { (profile, label) ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp)
                        .clickable { onSelect(profile) },
                    colors = CardDefaults.cardColors(
                        containerColor = if (profile == selected)
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                        else MaterialTheme.colorScheme.surface
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = label, modifier = Modifier.weight(1f))
                        if (profile == selected) {
                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = "Selected",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            FilledButton(onClick = onBack) { Text("Kembali") }
            FilledButton(onClick = { onSelect(selected); onNext() }) { Text("Lanjutkan") }
        }
    }
}

@Composable
fun CompletionScreen(
    faith: FaithProfile,
    routine: RoutineProfile,
    onComplete: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Profil Anda",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Agama/Kepercayaan:", style = MaterialTheme.typography.bodyMedium)
                Text(text = faith.displayName, style = MaterialTheme.typography.titleMedium)

                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "Rutinitas:", style = MaterialTheme.typography.bodyMedium)
                Text(text = routine.displayName, style = MaterialTheme.typography.titleMedium)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        FilledButton(
            onClick = onComplete,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Mulai Aplikasi")
        }
    }
}
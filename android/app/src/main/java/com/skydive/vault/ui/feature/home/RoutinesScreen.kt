package com.skydive.vault.ui.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.skydive.vault.ui.theme.DesignTokens
import com.skydive.vault.ui.theme.glassSurface

@Composable
fun RoutinesScreen(
    onBack: () -> Unit = {}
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
                text = "Routines",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = DesignTokens.Text.Primary
            )
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close",
                    tint = DesignTokens.Text.Primary
                )
            }
        }

        HorizontalDivider(color = DesignTokens.Glass.Border, thickness = 1.dp)

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Instant Commands",
            style = MaterialTheme.typography.titleMedium,
            color = DesignTokens.Text.Secondary,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(RoutineData.items) { item ->
                RoutineCard(item = item, onClick = { })
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Pilot Panel",
            style = MaterialTheme.typography.titleMedium,
            color = DesignTokens.Text.Secondary,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        Text(
            text = "Voice-guided routines are coming with the Pilot update.",
            style = MaterialTheme.typography.bodySmall,
            color = DesignTokens.Text.Tertiary,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}

data class RoutineData(
    val id: String,
    val name: String,
    val description: String
) {
    companion object {
        val items = listOf(
            RoutineData("alarm", "Alarm", "Set alarm"),
            RoutineData("timer", "Timer", "Start timer"),
            RoutineData("lamp", "Lamp", "Toggle lights"),
            RoutineData("volume", "Volume", "Adjust volume"),
            RoutineData("battery", "Battery", "Show battery info")
        )
    }
}

@Composable
fun RoutineCard(
    item: RoutineData,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .size(width = 96.dp, height = 104.dp)
            .glassSurface(radius = DesignTokens.RadiusLg)
            .clickable(onClick = onClick)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(
                    DesignTokens.DarkPalette.Primary.copy(alpha = 0.14f),
                    RoundedCornerShape(50)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = item.name.firstOrNull()?.uppercase() ?: "",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = DesignTokens.DarkPalette.Primary
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = item.name,
            style = MaterialTheme.typography.bodySmall,
            color = DesignTokens.Text.Primary,
            maxLines = 1
        )
    }
}

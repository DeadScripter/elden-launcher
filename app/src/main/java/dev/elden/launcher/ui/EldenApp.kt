package dev.elden.launcher.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.elden.launcher.settings.CpuTuning
import dev.elden.launcher.settings.Edition
import dev.elden.launcher.settings.FrameGenConfig
import dev.elden.launcher.settings.FrameGenQuality
import dev.elden.launcher.settings.GraphicsProfile

/** Root navigation: Home grid of games + settings detail. */
@Composable
fun EldenApp(onToggleTheme: () -> Unit, darkMode: Boolean) {
    var selectedEdition by remember { mutableStateOf<Edition?>(null) }

    if (selectedEdition == null) {
        HomeScreen(
            onSelect = { selectedEdition = it },
            onToggleTheme = onToggleTheme,
            darkMode = darkMode,
        )
    } else {
        GameDetailScreen(edition = selectedEdition!!, onBack = { selectedEdition = null })
    }
}

@Composable
private fun HomeScreen(onSelect: (Edition) -> Unit, onToggleTheme: () -> Unit, darkMode: Boolean) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("ELDEN LAUNCHER", style = MaterialTheme.typography.displaySmall)
        Text(
            "Unofficial launcher · bring your own game files",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Edition.entries.forEach { edition ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                onClick = { onSelect(edition) },
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text(edition.displayName, style = MaterialTheme.typography.titleLarge)
                    Text(
                        if (edition.requiresRcpc) "Experimental · requires RCpc ARM64 CPU"
                        else "Supported · .nup format",
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
        }
        OutlinedButton(onClick = onToggleTheme) {
            Text(if (darkMode) "Light theme" else "Dark theme")
        }
    }
}

@Composable
private fun GameDetailScreen(edition: Edition, onBack: () -> Unit) {
    var profile by remember { mutableStateOf(GraphicsProfile.Balanced) }
    var frameGen by remember { mutableStateOf(FrameGenConfig()) }
    var cpu by remember { mutableStateOf(CpuTuning()) }

    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(edition.displayName, style = MaterialTheme.typography.headlineSmall)

        Card {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Graphics profile", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    GraphicsProfile.entries.forEach { p ->
                        OutlinedButton(onClick = { profile = p }) {
                            Text(p.label)
                        }
                    }
                }
                Text(profile.description, style = MaterialTheme.typography.bodySmall)
            }
        }

        Card {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Frame generation", style = MaterialTheme.typography.titleMedium)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(checked = frameGen.enabled, onCheckedChange = { frameGen = frameGen.copy(enabled = it) })
                    Text("  Enabled (adaptive pacing)")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FrameGenQuality.entries.forEach { q ->
                        OutlinedButton(onClick = { frameGen = frameGen.copy(quality = q, enabled = q != FrameGenQuality.Off) }) {
                            Text(q.name)
                        }
                    }
                }
                Text("Multiplier: ${frameGen.multiplier}x", style = MaterialTheme.typography.bodySmall)
                Slider(
                    value = frameGen.multiplier.toFloat(),
                    onValueChange = { frameGen = frameGen.copy(multiplier = it.toInt().coerceIn(2, 4)) },
                    valueRange = 2f..4f,
                    steps = 1,
                )
            }
        }

        Card {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("CPU tuning", style = MaterialTheme.typography.titleMedium)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(checked = cpu.allowMidCluster, onCheckedChange = { cpu = cpu.copy(allowMidCluster = it) })
                    Text("  Use mid cluster")
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(checked = cpu.enableSustainedPerf, onCheckedChange = { cpu = cpu.copy(enableSustainedPerf = it) })
                    Text("  Sustained performance mode")
                }
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = onBack) { Text("Back") }
            Button(onClick = { /* launch flow handled by GameRuntime */ }) { Text("Prepare & Launch") }
        }
    }
}

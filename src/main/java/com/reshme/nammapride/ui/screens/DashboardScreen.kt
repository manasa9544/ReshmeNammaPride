package com.reshme.nammapride.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.reshme.nammapride.logic.SericultureLogic
import com.reshme.nammapride.navigation.Screen
import com.reshme.nammapride.ui.components.AdviceCard
import com.reshme.nammapride.ui.components.ClimateDial
import com.reshme.nammapride.viewmodel.ReshmeViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: ReshmeViewModel,
    batchId: Int,
    startDate: Long
) {
    val entries by viewModel.getEntriesForBatch(batchId).collectAsState(initial = emptyList())
    val day = SericultureLogic.getDayFromTimestamp(startDate)
    val instar = SericultureLogic.getInstarStage(day)
    val latest = entries.lastOrNull()
    val advice = if (latest != null) SericultureLogic.getAdvice(latest.temperature, latest.humidity, instar) else null
    val dateFormat = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
    var showDialog by remember { mutableStateOf(false) }
    var entryToDelete by remember { mutableStateOf<com.reshme.nammapride.data.ClimateEntry?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Day $day | Instar $instar") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate(Screen.Home.route) { popUpTo(Screen.Home.route) } }) {
                        Icon(Icons.Default.ArrowBack, "Home")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(Screen.ClimateEntry.createRoute(batchId, startDate)) }) {
                Icon(Icons.Default.Add, "Log Climate")
            }
        }
    ) { padding ->
        LazyColumn(
            Modifier
                .padding(padding)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item { Spacer(Modifier.height(16.dp)) }

            if (SericultureLogic.isHarvestTime(day)) {
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF4CAF50))) {
                        Text(
                            "🎉 Harvest Time! Day $day",
                            modifier = Modifier.padding(16.dp),
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                }
            }

            if (latest != null && advice != null) {
                item {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        ClimateDial(latest.temperature, 15f, 35f, "°C", "Temperature", advice.color)
                        ClimateDial(latest.humidity, 50f, 95f, "%", "Humidity", advice.color)
                    }
                    Spacer(Modifier.height(24.dp))
                    AdviceCard(advice = advice)
                    Spacer(Modifier.height(24.dp))
                }
            } else {
                item {
                    Text(
                        "No data yet. Tap + to log today's climate",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(Modifier.height(24.dp))
                }
            }

            item {
                Text(
                    "Recent Entries: ${entries.size}",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(Modifier.height(8.dp))
            }

            items(entries.reversed()) { entry ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(
                        Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                "Day ${SericultureLogic.getDayFromTimestamp(entry.timestamp)} - ${entry.temperature}°C, ${entry.humidity}%",
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                dateFormat.format(Date(entry.timestamp)),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                            )
                        }
                        IconButton(onClick = {
                            entryToDelete = entry
                            showDialog = true
                        }) {
                            Icon(Icons.Default.Delete, "Delete", tint = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(80.dp)) }
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("Delete Entry?") },
                text = { Text("Delete this climate reading? This cannot be undone.") },
                confirmButton = {
                    TextButton(onClick = {
                        entryToDelete?.let { viewModel.deleteClimateEntry(it) }
                        showDialog = false
                    }) { Text("Delete", color = MaterialTheme.colorScheme.error) }
                },
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) { Text("Cancel") }
                }
            )
        }
    }
}
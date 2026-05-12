package com.reshme.nammapride.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.reshme.nammapride.logic.SericultureLogic
import com.reshme.nammapride.viewmodel.ReshmeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClimateEntryScreen(
    navController: NavController,
    viewModel: ReshmeViewModel,
    batchId: Int,
    startDate: Long
) {
    var temp by remember { mutableStateOf("") }
    var humidity by remember { mutableStateOf("") }
    val day = SericultureLogic.getDayFromTimestamp(startDate)
    val instar = SericultureLogic.getInstarStage(day)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Log Climate - Day $day | Instar $instar") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = temp,
                onValueChange = { temp = it },
                label = { Text("Temperature (°C)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(
                value = humidity,
                onValueChange = { humidity = it },
                label = { Text("Humidity (%)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = {
                    viewModel.insertClimateEntry(batchId, temp.toFloat(), humidity.toFloat(), startDate)
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                enabled = temp.isNotBlank() && humidity.isNotBlank()
            ) { Text("Save Entry") }
        }
    }
}
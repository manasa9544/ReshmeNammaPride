package com.reshme.nammapride.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.reshme.nammapride.navigation.Screen
import com.reshme.nammapride.viewmodel.ReshmeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewBatchScreen(navController: NavController, viewModel: ReshmeViewModel) {
    var breed by remember { mutableStateOf("Pure Mysore") }
    var notes by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Start New Batch") },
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
                value = breed,
                onValueChange = { breed = it },
                label = { Text("Silkworm Breed") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Notes (Optional)") },
                modifier = Modifier.fillMaxWidth().height(120.dp)
            )
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = {
                    viewModel.insertBatch(breed, notes) { batchId ->
                        navController.navigate(Screen.Dashboard.createRoute(batchId.toInt(), System.currentTimeMillis())) {
                            popUpTo(Screen.Home.route)
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) { Text("Create Batch & Start Monitoring") }
        }
    }
}
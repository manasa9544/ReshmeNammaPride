package com.reshme.nammapride.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.reshme.nammapride.R
import com.reshme.nammapride.navigation.Screen

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Reshme Logo",
            modifier = Modifier.size(180.dp)
        )
        Spacer(Modifier.height(16.dp))
        Text("Namma Pride", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Text("Sericulture Climate Advisor", fontSize = 16.sp, color = MaterialTheme.colorScheme.secondary)
        Spacer(Modifier.height(48.dp))

        Button(
            onClick = { navController.navigate(Screen.NewBatch.route) },
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) { Text("Start New Batch", fontSize = 18.sp) }

        Spacer(Modifier.height(16.dp))

        OutlinedButton(
            onClick = { navController.navigate(Screen.BatchHistory.route) },
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) { Text("View Batch History", fontSize = 18.sp) }
    }
}
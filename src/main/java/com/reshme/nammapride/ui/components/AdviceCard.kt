package com.reshme.nammapride.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.reshme.nammapride.logic.ClimateAdvice

@Composable
fun AdviceCard(advice: ClimateAdvice, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = advice.color.copy(alpha = 0.2f)
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "💡",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(end = 12.dp)
            )
            Column {
                Text(
                    text = advice.message,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface  // Changed from Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = advice.message,
                    fontSize = 14.sp,
                    color = Color.Black
                )
            }
        }
    }
}
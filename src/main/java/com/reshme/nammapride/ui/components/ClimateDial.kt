package com.reshme.nammapride.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ClimateDial(
    value: Float,
    min: Float,
    max: Float,
    unit: String,
    label: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    val sweepAngle by animateFloatAsState(
        targetValue = ((value - min) / (max - min) * 240f).coerceIn(0f, 240f),
        animationSpec = tween(1000), label = ""
    )

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(140.dp)) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawArc(
                    color = Color.LightGray.copy(alpha = 0.3f),
                    startAngle = 150f,
                    sweepAngle = 240f,
                    useCenter = false,
                    style = Stroke(width = 20f, cap = StrokeCap.Round)
                )
                drawArc(
                    color = color,
                    startAngle = 150f,
                    sweepAngle = sweepAngle,
                    useCenter = false,
                    style = Stroke(width = 20f, cap = StrokeCap.Round)
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "%.1f".format(value), fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text(text = unit, fontSize = 14.sp, color = Color.Gray)
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(text = label, fontSize = 16.sp, fontWeight = FontWeight.Medium)
    }
}
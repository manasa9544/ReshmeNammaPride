package com.reshme.nammapride.logic

import androidx.compose.ui.graphics.Color

data class ClimateAdvice(
    val message: String,
    val color: Color,
    val status: Status
)

enum class Status { OPTIMAL, CAUTION, DANGER }

object SericultureLogic {

    fun getDayFromTimestamp(startDate: Long): Int {
        val diff = System.currentTimeMillis() - startDate
        return (diff / (1000 * 60 * 60 * 24)).toInt() + 1
    }

    fun getInstarStage(day: Int): Int {
        return when (day) {
            in 1..7 -> 1    // Instar 1: Day 1-7
            in 8..12 -> 2   // Instar 2: Day 8-12
            in 13..18 -> 3  // Instar 3: Day 13-18
            in 19..24 -> 4  // Instar 4: Day 19-24
            in 25..28 -> 5  // Instar 5: Day 25-28
            else -> 5
        }
    }

    fun isHarvestTime(day: Int): Boolean = day >= 25 // Harvest starts Instar 5 end

    fun getAdvice(temp: Float, humidity: Float, instar: Int): ClimateAdvice {
        // Correct ranges for each Instar based on sericulture standards
        val (tempMin, tempMax, humMin, humMax) = when (instar) {
            1 -> listOf(26f, 28f, 85f, 90f)  // Instar 1: 26-28°C, 85-90%
            2 -> listOf(26f, 27f, 85f, 90f)  // Instar 2: 26-27°C, 85-90%
            3 -> listOf(25f, 26f, 80f, 85f)  // Instar 3: 25-26°C, 80-85%
            4 -> listOf(24f, 25f, 75f, 80f)  // Instar 4: 24-25°C, 75-80%
            5 -> listOf(23f, 24f, 70f, 75f)  // Instar 5: 23-24°C, 70-75%
            else -> listOf(24f, 28f, 70f, 90f)
        }

        val tempStatus = when {
            temp < tempMin - 1f || temp > tempMax + 1f -> Status.DANGER   // ±1°C = Red
            temp < tempMin || temp > tempMax -> Status.CAUTION           // Outside safe = Yellow
            else -> Status.OPTIMAL                                       // Inside safe = Green
        }

        val humStatus = when {
            humidity < humMin - 3f || humidity > humMax + 3f -> Status.DANGER  // ±3% = Red
            humidity < humMin || humidity > humMax -> Status.CAUTION          // Outside safe = Yellow
            else -> Status.OPTIMAL                                             // Inside safe = Green
        }

        val overallStatus = when {
            tempStatus == Status.DANGER || humStatus == Status.DANGER -> Status.DANGER
            tempStatus == Status.CAUTION || humStatus == Status.CAUTION -> Status.CAUTION
            else -> Status.OPTIMAL
        }

        val color = when (overallStatus) {
            Status.OPTIMAL -> Color(0xFF4CAF50) // Green
            Status.CAUTION -> Color(0xFFFFC107) // Yellow
            Status.DANGER -> Color(0xFFF44336)  // Red
        }

        val message = when (overallStatus) {
            Status.OPTIMAL -> "SAFE: Temp ${temp}°C / Humidity ${humidity}% perfect for Instar $instar"
            Status.CAUTION -> "CAUTION: Temp ${temp}°C / Humidity ${humidity}% slightly risky for Instar $instar"
            Status.DANGER -> "DANGER: Temp ${temp}°C / Humidity ${humidity}% risky for Instar $instar. Act now!"
        }

        return ClimateAdvice(message, color, overallStatus)
    }
}
package com.reshme.nammapride.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "climate_entries")
data class ClimateEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val batchId: Int,
    val timestamp: Long,
    val temperature: Float,
    val humidity: Float,
    val instarStage: Int
)
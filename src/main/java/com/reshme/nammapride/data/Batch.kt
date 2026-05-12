package com.reshme.nammapride.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "batches")
data class Batch(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val startDate: Long,
    val breed: String,
    val notes: String = ""
)
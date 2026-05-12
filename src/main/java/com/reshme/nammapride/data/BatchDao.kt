package com.reshme.nammapride.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BatchDao {
    @Insert
    suspend fun insertBatch(batch: Batch): Long

    @Query("SELECT * FROM batches ORDER BY startDate DESC")
    fun getAllBatches(): Flow<List<Batch>>

    @Delete
    suspend fun delete(batch: Batch)
}
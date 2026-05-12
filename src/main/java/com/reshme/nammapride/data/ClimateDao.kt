package com.reshme.nammapride.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ClimateDao {
    @Insert
    suspend fun insertEntry(entry: ClimateEntry)

    @Query("SELECT * FROM climate_entries WHERE batchId = :batchId ORDER BY timestamp ASC")
    fun getEntriesForBatch(batchId: Int): Flow<List<ClimateEntry>>

    @Query("SELECT * FROM climate_entries WHERE batchId = :batchId ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestEntryForBatch(batchId: Int): ClimateEntry?

    @Delete
    suspend fun delete(entry: ClimateEntry)

    @Query("DELETE FROM climate_entries WHERE batchId = :batchId")
    suspend fun deleteEntriesForBatch(batchId: Int)
}
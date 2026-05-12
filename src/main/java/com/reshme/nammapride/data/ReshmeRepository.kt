package com.reshme.nammapride.data

import kotlinx.coroutines.flow.Flow

class ReshmeRepository(
    private val batchDao: BatchDao,
    private val climateDao: ClimateDao  // Changed from ClimateEntryDao
) {
    val allBatches: Flow<List<Batch>> = batchDao.getAllBatches()

    fun getEntriesForBatch(batchId: Int): Flow<List<ClimateEntry>> {
        return climateDao.getEntriesForBatch(batchId)
    }

    suspend fun insertBatch(batch: Batch): Long {
        return batchDao.insertBatch(batch)
    }

    suspend fun insertClimateEntry(entry: ClimateEntry) {
        climateDao.insertEntry(entry)
    }

    suspend fun getLatestEntry(batchId: Int): ClimateEntry? {
        return climateDao.getLatestEntryForBatch(batchId)
    }

    suspend fun deleteBatch(batch: Batch) {
        climateDao.deleteEntriesForBatch(batch.id)
        batchDao.delete(batch)
    }

    suspend fun deleteClimateEntry(entry: ClimateEntry) {
        climateDao.delete(entry)
    }
}
package com.reshme.nammapride.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.reshme.nammapride.data.*
import com.reshme.nammapride.logic.SericultureLogic
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class ReshmeViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ReshmeRepository
    val allBatches: Flow<List<Batch>>

    init {
        val database = AppDatabase.getDatabase(application)
        repository = ReshmeRepository(database.batchDao(), database.climateDao())
        allBatches = repository.allBatches
    }

    fun getEntriesForBatch(batchId: Int): Flow<List<ClimateEntry>> {
        return repository.getEntriesForBatch(batchId)
    }

    fun insertBatch(breed: String, notes: String, onComplete: (Long) -> Unit) {
        viewModelScope.launch {
            val batch = Batch(startDate = System.currentTimeMillis(), breed = breed, notes = notes)
            val id = repository.insertBatch(batch)
            onComplete(id)
        }
    }

    fun insertClimateEntry(batchId: Int, temp: Float, humidity: Float, startDate: Long) {
        viewModelScope.launch {
            val day = SericultureLogic.getDayFromTimestamp(startDate) // Calculate day here
            val instar = SericultureLogic.getInstarStage(day)
            val entry = ClimateEntry(
                batchId = batchId,
                timestamp = System.currentTimeMillis(),
                temperature = temp,
                humidity = humidity,
                instarStage = instar
            )
            repository.insertClimateEntry(entry)
        }
    }

    suspend fun getLatestEntry(batchId: Int): ClimateEntry? {
        return repository.getLatestEntry(batchId)
    }

    fun deleteBatch(batch: Batch) {
        viewModelScope.launch {
            repository.deleteBatch(batch)
        }
    }

    fun deleteClimateEntry(entry: ClimateEntry) {
        viewModelScope.launch {
            repository.deleteClimateEntry(entry)
        }
    }
}
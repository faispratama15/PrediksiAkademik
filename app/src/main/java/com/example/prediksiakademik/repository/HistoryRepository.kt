
package com.example.prediksiakademik.repository

import com.example.prediksiakademik.data.local.HistoryDao
import com.example.prediksiakademik.data.local.PredictionHistory

class HistoryRepository(
    private val historyDao: HistoryDao
) {

    val allHistory = historyDao.getAllHistory()

    suspend fun insert(history: PredictionHistory) {
        historyDao.insert(history)
    }

    suspend fun delete(historyId: Int) {
        historyDao.deleteHistory(historyId)
    }

    suspend fun deleteAll() {
        historyDao.deleteAllHistory()
    }
}

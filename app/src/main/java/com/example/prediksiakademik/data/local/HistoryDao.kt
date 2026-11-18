
package com.example.prediksiakademik.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HistoryDao {

    @Insert
    suspend fun insert(history: PredictionHistory)

    @Query(
        "SELECT * FROM prediction_history ORDER BY createdAt DESC"
    )
    fun getAllHistory(): Flow<List<PredictionHistory>>

    @Query(
        "DELETE FROM prediction_history WHERE id = :historyId"
    )
    suspend fun deleteHistory(historyId: Int)

    @Query("DELETE FROM prediction_history")
    suspend fun deleteAllHistory()
}

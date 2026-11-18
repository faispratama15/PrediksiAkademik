
package com.example.prediksiakademik.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "prediction_history")
data class PredictionHistory(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val targetSemester: Int,

    val prediksiNilai: Double,

    val kategoriPerforma: String,

    val algoritma: String,

    val semester1: Double,

    val semester2: Double?,

    val semester3: Double?,

    val semester4: Double?,

    val semester5: Double?,

    val createdAt: Long = System.currentTimeMillis()
)

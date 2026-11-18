
package com.example.prediksiakademik.data.model

import com.google.gson.annotations.SerializedName

data class PredictionResponse(

    val status: String,

    @SerializedName("semester_prediksi")
    val semesterPrediksi: Int,

    @SerializedName("prediksi_nilai")
    val prediksiNilai: Double,

    @SerializedName("kategori_performa")
    val kategoriPerforma: String,

    val algoritma: String,

    @SerializedName("nilai_input")
    val nilaiInput: Map<String, Double>
)

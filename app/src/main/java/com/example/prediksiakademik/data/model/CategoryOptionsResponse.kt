
package com.example.prediksiakademik.data.model

import com.google.gson.annotations.SerializedName

data class CategoryOptionsResponse(
    @SerializedName("status")
    val status: String,

    @SerializedName("angkatan")
    val angkatan: List<Int>,

    @SerializedName("id_prodi")
    val idProdi: List<Int>,

    @SerializedName("kabupaten")
    val kabupaten: List<Int>,

    @SerializedName("jeniskelamin")
    val jenisKelamin: List<Int>,

    @SerializedName("sma")
    val sma: List<Int>
)

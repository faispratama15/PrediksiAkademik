
package com.example.prediksiakademik.data.model

import com.google.gson.annotations.SerializedName

data class PredictionRequest(

    @SerializedName("target_semester")
    val targetSemester: Int,

    @SerializedName("semester_1")
    val semester1: Double?,

    @SerializedName("semester_2")
    val semester2: Double? = null,

    @SerializedName("semester_3")
    val semester3: Double? = null,

    @SerializedName("semester_4")
    val semester4: Double? = null,

    @SerializedName("semester_5")
    val semester5: Double? = null
)

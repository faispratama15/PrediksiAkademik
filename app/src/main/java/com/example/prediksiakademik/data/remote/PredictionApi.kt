
package com.example.prediksiakademik.data.remote

import com.example.prediksiakademik.data.model.PredictionRequest
import com.example.prediksiakademik.data.model.PredictionResponse

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface PredictionApi {

    @POST("predict")
    suspend fun predict(
        @Body request: PredictionRequest
    ): Response<PredictionResponse>
}

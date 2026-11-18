
package com.example.prediksiakademik.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope

import com.example.prediksiakademik.data.local.HistoryDatabase
import com.example.prediksiakademik.data.local.PredictionHistory
import com.example.prediksiakademik.data.model.PredictionRequest
import com.example.prediksiakademik.data.model.PredictionResponse
import com.example.prediksiakademik.data.remote.RetrofitClient
import com.example.prediksiakademik.repository.HistoryRepository

import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class PredictionUiState(
    val isLoading: Boolean = false,
    val result: PredictionResponse? = null,
    val error: String? = null
)

class PredictionViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val database = HistoryDatabase.getDatabase(application)

    private val repository = HistoryRepository(
        database.historyDao()
    )

    val historyList = repository.allHistory.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    var uiState by mutableStateOf(PredictionUiState())
        private set

    fun predict(request: PredictionRequest) {

        viewModelScope.launch {

            uiState = PredictionUiState(isLoading = true)

            try {

                val response =
                    RetrofitClient.instance.predict(request)

                if (response.isSuccessful) {

                    val result = response.body()

                    if (result != null) {

                        // Simpan hasil prediksi ke Room
                        repository.insert(
                            PredictionHistory(
                                targetSemester = result.semesterPrediksi,
                                prediksiNilai = result.prediksiNilai,
                                kategoriPerforma = result.kategoriPerforma,
                                algoritma = result.algoritma,
                                semester1 = request.semester1 ?: 0.0,
                                semester2 = request.semester2,
                                semester3 = request.semester3,
                                semester4 = request.semester4,
                                semester5 = request.semester5
                            )
                        )

                        uiState = PredictionUiState(
                            result = result
                        )

                    } else {

                        uiState = PredictionUiState(
                            error = "Respons server kosong."
                        )
                    }

                } else {

                    val errorBody = response.errorBody()?.string()

                    uiState = PredictionUiState(
                        error = "HTTP ${response.code()}: " +
                                "${errorBody ?: "Prediksi gagal"}"
                    )
                }

            } catch (e: Exception) {

                uiState = PredictionUiState(
                    error = "Terjadi kesalahan: " +
                            "${e.localizedMessage ?: "Kesalahan tidak diketahui"}"
                )
            }
        }
    }

    fun deleteHistory(historyId: Int) {
        viewModelScope.launch {
            repository.delete(historyId)
        }
    }

    fun deleteAllHistory() {
        viewModelScope.launch {
            repository.deleteAll()
        }
    }

    fun resetResult() {
        uiState = PredictionUiState()
    }
}

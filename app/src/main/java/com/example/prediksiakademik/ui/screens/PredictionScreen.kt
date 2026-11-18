
@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.prediksiakademik.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.prediksiakademik.data.model.PredictionRequest
import com.example.prediksiakademik.ui.theme.Lavender
import com.example.prediksiakademik.ui.theme.PurplePrimary
import com.example.prediksiakademik.viewmodel.PredictionViewModel
import java.util.Locale

@Composable
fun PredictionScreen(
    viewModel: PredictionViewModel = viewModel()
) {
    val state = viewModel.uiState

    var targetSemester by remember { mutableIntStateOf(6) }
    var targetExpanded by remember { mutableStateOf(false) }

    val semesterValues = remember {
        mutableStateListOf("", "", "", "", "")
    }

    var validationError by remember {
        mutableStateOf<String?>(null)
    }

    val requiredInputs = targetSemester - 1

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        // HEADER
        Column(
            verticalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Lavender
            ) {
                Text(
                    text = "ACADEMIC PREDICTION",
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 7.dp
                    ),
                    color = PurplePrimary,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "Prediksi Akademik",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Perkirakan performa akademikmu berdasarkan nilai semester sebelumnya.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // TARGET SEMESTER
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "01  |  Target Prediksi",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = PurplePrimary
                )

                Text(
                    text = "Pilih semester yang ingin diprediksi.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                ExposedDropdownMenuBox(
                    expanded = targetExpanded,
                    onExpandedChange = {
                        if (!state.isLoading) {
                            targetExpanded = !targetExpanded
                        }
                    }
                ) {
                    OutlinedTextField(
                        value = "Semester $targetSemester",
                        onValueChange = {},
                        readOnly = true,
                        label = {
                            Text("Target Semester")
                        },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(
                                expanded = targetExpanded
                            )
                        },
                        modifier = Modifier
                            .menuAnchor(
                                type = ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                enabled = !state.isLoading
                            )
                            .fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        enabled = !state.isLoading,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PurplePrimary
                        )
                    )

                    ExposedDropdownMenu(
                        expanded = targetExpanded,
                        onDismissRequest = {
                            targetExpanded = false
                        }
                    ) {
                        (2..6).forEach { semester ->
                            DropdownMenuItem(
                                text = {
                                    Text("Semester $semester")
                                },
                                onClick = {
                                    targetSemester = semester
                                    targetExpanded = false
                                    validationError = null
                                    viewModel.resetResult()
                                }
                            )
                        }
                    }
                }
            }
        }

        // INPUT NILAI
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "02  |  Nilai Akademik",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = PurplePrimary
                )

                Text(
                    text = "Masukkan nilai dari semester sebelumnya. Gunakan rentang nilai 0 sampai 4.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                repeat(requiredInputs) { index ->

                    Column(
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Semester ${index + 1}",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold
                        )

                        OutlinedTextField(
                            value = semesterValues[index],
                            onValueChange = { newValue ->
                                val normalized = newValue.replace(',', '.')

                                val validFormat =
                                    normalized.isEmpty() ||
                                            normalized.matches(
                                                Regex("^-?\\d{0,1}(\\.\\d{0,4})?$")
                                            )

                                if (validFormat) {
                                    semesterValues[index] = newValue
                                    validationError = null
                                }
                            },
                            placeholder = {
                                Text("Contoh: 3.50")
                            },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Text
                            ),
                            singleLine = true,
                            enabled = !state.isLoading,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PurplePrimary,
                                focusedLabelColor = PurplePrimary
                            )
                        )
                    }
                }

                Text(
                    text = "Jumlah nilai yang harus diisi: $requiredInputs",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // VALIDASI
        validationError?.let { message ->
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = message,
                    modifier = Modifier.padding(14.dp),
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        // TOMBOL PREDIKSI
        Button(
            onClick = {
                val values = semesterValues
                    .take(requiredInputs)
                    .map { input ->
                        input.replace(',', '.').toDoubleOrNull()
                    }

                if (values.any { it == null }) {
                    validationError =
                        "Lengkapi semua nilai semester sebelumnya."
                    return@Button
                }

                val validValues = values.filterNotNull()

                if (
                    validValues.any {
                        !it.isFinite() || it !in 0.0..4.0
                    }
                ) {
                    validationError =
                        "Nilai harus berada pada rentang 0 sampai 4."
                    return@Button
                }

                validationError = null

                viewModel.predict(
                    PredictionRequest(
                        targetSemester = targetSemester,
                        semester1 = validValues[0],
                        semester2 = validValues.getOrNull(1),
                        semester3 = validValues.getOrNull(2),
                        semester4 = validValues.getOrNull(3),
                        semester5 = validValues.getOrNull(4)
                    )
                )
            },
            enabled = !state.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PurplePrimary
            )
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    strokeWidth = 2.dp
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text("Memproses Prediksi...")
            } else {
                Text(
                    text = "Proses Prediksi  →",
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // ERROR DARI VIEWMODEL
        state.error?.let { message ->
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        // HASIL PREDIKSI
        state.result?.let { result ->

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Lavender
                )
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "03  |  Hasil Prediksi",
                        color = PurplePrimary,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "Semester ${result.semesterPrediksi}",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Text(
                        text = String.format(
                            Locale.US,
                            "%.4f",
                            result.prediksiNilai
                        ),
                        style = MaterialTheme.typography.displayMedium,
                        color = PurplePrimary,
                        fontWeight = FontWeight.Bold
                    )

                    HorizontalDivider()

                    Text(
                        text = "Kategori Performa",
                        style = MaterialTheme.typography.labelLarge
                    )

                    Text(
                        text = result.kategoriPerforma,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = PurplePrimary
                    )

                    Text(
                        text = "Algoritma: ${result.algoritma}",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Text(
                        text = "Hasil ini merupakan estimasi berdasarkan nilai semester sebelumnya, bukan jaminan nilai akademik yang akan diperoleh.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    OutlinedButton(
                        onClick = {
                            viewModel.resetResult()

                            semesterValues.indices.forEach {
                                semesterValues[it] = ""
                            }

                            validationError = null
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Prediksi Ulang")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

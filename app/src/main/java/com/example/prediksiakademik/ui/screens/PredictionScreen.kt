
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
import com.example.prediksiakademik.viewmodel.PredictionViewModel
import java.util.Locale

@Composable
fun PredictionScreen(
    viewModel: PredictionViewModel = viewModel()
) {
    val state = viewModel.uiState

    var targetSemester by remember {
        mutableIntStateOf(6)
    }

    var targetExpanded by remember {
        mutableStateOf(false)
    }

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
            .padding(horizontal = 20.dp, vertical = 22.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {

        // HEADER
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.tertiary
            ) {
                Text(
                    text = "ACADEMIC PREDICTION",
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 7.dp
                    ),
                    color = MaterialTheme.colorScheme.onTertiary,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "Prediksi Akademik",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "Perkirakan performa akademik berdasarkan nilai semester sebelumnya.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // INFORMASI ALUR
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.tertiary
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "i",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "Masukkan nilai semester sebelumnya dengan skala 0 sampai 4.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onTertiary
                )
            }
        }

        // 01. TARGET SEMESTER
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SectionHeaderPrediction(
                number = "01",
                title = "Target Prediksi",
                subtitle = "Tentukan semester yang ingin diprediksi."
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                border = CardDefaults.outlinedCardBorder()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Pilih Semester Tujuan",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold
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
                            shape = RoundedCornerShape(10.dp),
                            enabled = !state.isLoading,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                focusedLabelColor = MaterialTheme.colorScheme.primary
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

                    Text(
                        text = "Sistem akan menggunakan nilai semester 1 sampai ${targetSemester - 1}.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // 02. INPUT NILAI
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SectionHeaderPrediction(
                number = "02",
                title = "Nilai Akademik",
                subtitle = "Masukkan nilai dari semester sebelumnya."
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                border = CardDefaults.outlinedCardBorder()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Data Nilai Semester",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.tertiary
                        ) {
                            Text(
                                text = "$requiredInputs Input",
                                modifier = Modifier.padding(
                                    horizontal = 10.dp,
                                    vertical = 6.dp
                                ),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onTertiary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant
                    )

                    repeat(requiredInputs) { index ->
                        Column(
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Semester ${index + 1}",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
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
                                    keyboardType = KeyboardType.Decimal
                                ),
                                singleLine = true,
                                enabled = !state.isLoading,
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(10.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                                    focusedLabelColor = MaterialTheme.colorScheme.primary
                                )
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.tertiary.copy(
                            alpha = 0.65f
                        )
                    ) {
                        Text(
                            text = "Rentang nilai yang diperbolehkan: 0 – 4",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(11.dp),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onTertiary
                        )
                    }
                }
            }
        }

        // VALIDASI
        validationError?.let { message ->
            Card(
                modifier = Modifier.fillMaxWidth(),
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
                .height(54.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(21.dp),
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
            Card(
                modifier = Modifier.fillMaxWidth(),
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

        // 03. HASIL PREDIKSI
        state.result?.let { result ->

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SectionHeaderPrediction(
                    number = "03",
                    title = "Hasil Prediksi",
                    subtitle = "Estimasi performa akademik Anda."
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = "HASIL ESTIMASI NILAI",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary.copy(
                                alpha = 0.8f
                            )
                        )

                        Text(
                            text = "Semester ${result.semesterPrediksi}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimary
                        )

                        Text(
                            text = String.format(
                                Locale.US,
                                "%.4f",
                                result.prediksiNilai
                            ),
                            style = MaterialTheme.typography.displayMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )

                        HorizontalDivider(
                            color = MaterialTheme.colorScheme.onPrimary.copy(
                                alpha = 0.35f
                            )
                        )

                        Text(
                            text = "Kategori Performa",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimary.copy(
                                alpha = 0.85f
                            )
                        )

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.onPrimary
                        ) {
                            Text(
                                text = result.kategoriPerforma,
                                modifier = Modifier.padding(
                                    horizontal = 14.dp,
                                    vertical = 8.dp
                                ),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Text(
                            text = "Algoritma: ${result.algoritma}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }

                Text(
                    text = "Hasil prediksi merupakan estimasi berdasarkan nilai semester sebelumnya, bukan jaminan nilai akademik yang akan diperoleh.",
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
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Prediksi Ulang")
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun SectionHeaderPrediction(
    number: String,
    title: String,
    subtitle: String
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = MaterialTheme.colorScheme.tertiary
        ) {
            Text(
                text = number,
                modifier = Modifier.padding(
                    horizontal = 12.dp,
                    vertical = 10.dp
                ),
                color = MaterialTheme.colorScheme.onTertiary,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleSmall
            )
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

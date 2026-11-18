
package com.example.prediksiakademik.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.prediksiakademik.data.local.PredictionHistory
import com.example.prediksiakademik.ui.theme.Lavender
import com.example.prediksiakademik.ui.theme.PurplePrimary
import com.example.prediksiakademik.viewmodel.PredictionViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HistoryScreen(
    viewModel: PredictionViewModel = viewModel()
) {
    val history by viewModel.historyList.collectAsState()

    var selectedHistory by remember {
        mutableStateOf<PredictionHistory?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {

        Text(
            text = "Riwayat Prediksi",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Daftar hasil prediksi akademik yang pernah dilakukan.",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (history.isEmpty()) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 50.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = "◷",
                    style = MaterialTheme.typography.displayLarge,
                    color = PurplePrimary
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Belum Ada Riwayat",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Hasil prediksi yang berhasil akan tersimpan di sini.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

        } else {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${history.size} Riwayat Prediksi",
                    fontWeight = FontWeight.SemiBold
                )

                TextButton(
                    onClick = {
                        viewModel.deleteAllHistory()
                    }
                ) {
                    Text(
                        text = "Hapus Semua",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                items(
                    items = history,
                    key = { it.id }
                ) { item ->

                    HistoryCard(
                        item = item,
                        onDetail = {
                            selectedHistory = item
                        },
                        onDelete = {
                            viewModel.deleteHistory(item.id)
                        }
                    )
                }
            }
        }
    }

    // DIALOG DETAIL RIWAYAT
    selectedHistory?.let { item ->

        HistoryDetailDialog(
            item = item,
            onDismiss = {
                selectedHistory = null
            }
        )
    }
}

@Composable
private fun HistoryCard(
    item: PredictionHistory,
    onDetail: () -> Unit,
    onDelete: () -> Unit
) {
    val date = SimpleDateFormat(
        "dd MMM yyyy, HH:mm",
        Locale("id", "ID")
    ).format(Date(item.createdAt))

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
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Semester ${item.targetSemester}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Surface(
                    color = Lavender,
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        text = item.kategoriPerforma,
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 6.dp
                        ),
                        color = PurplePrimary,
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }

            Text(
                text = String.format(
                    Locale.US,
                    "%.4f",
                    item.prediksiNilai
                ),
                style = MaterialTheme.typography.headlineMedium,
                color = PurplePrimary,
                fontWeight = FontWeight.Bold
            )

            HorizontalDivider()

            Text(
                text = "Algoritma: ${item.algoritma}",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = date,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                TextButton(onClick = onDelete) {
                    Text(
                        text = "Hapus Riwayat",
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Button(
                    onClick = onDetail,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Lihat Detail")
                }
            }
        }
    }
}

@Composable
private fun HistoryDetailDialog(
    item: PredictionHistory,
    onDismiss: () -> Unit
) {

    val date = SimpleDateFormat(
        "dd MMMM yyyy, HH:mm",
        Locale("id", "ID")
    ).format(Date(item.createdAt))

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text(
                text = "Detail Prediksi",
                fontWeight = FontWeight.Bold
            )
        },

        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 450.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                // HASIL PREDIKSI
                Surface(
                    color = Lavender,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {

                        Text(
                            text = "Prediksi Semester ${item.targetSemester}",
                            color = PurplePrimary,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = String.format(
                                Locale.US,
                                "%.4f",
                                item.prediksiNilai
                            ),
                            style = MaterialTheme.typography.headlineLarge,
                            color = PurplePrimary,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Kategori: ${item.kategoriPerforma}",
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                HorizontalDivider()

                Text(
                    text = "Nilai Semester Sebelumnya",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )


                if (item.targetSemester >= 2) {
                    DetailValueRow("Semester 1", item.semester1)
                }

                if (item.targetSemester >= 3) {
                    DetailValueRow("Semester 2", item.semester2)
                }

                if (item.targetSemester >= 4) {
                    DetailValueRow("Semester 3", item.semester3)
                }

                if (item.targetSemester >= 5) {
                    DetailValueRow("Semester 4", item.semester4)
                }

                if (item.targetSemester >= 6) {
                    DetailValueRow("Semester 5", item.semester5)
                }


                HorizontalDivider()

                Text(
                    text = "Informasi Model",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Text("Algoritma: ${item.algoritma}")
                Text("Target: Semester ${item.targetSemester}")
                Text("Tanggal: $date")

                Text(
                    text = "Hasil ini merupakan estimasi berdasarkan nilai semester sebelumnya.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },

        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Tutup")
            }
        },

        shape = RoundedCornerShape(24.dp)
    )
}

@Composable
private fun DetailValueRow(
    semester: String,
    value: Double?
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = semester,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            text = value?.let {
                String.format(Locale.US, "%.2f", it)
            } ?: "-",
            fontWeight = FontWeight.Bold
        )
    }
}


package com.example.prediksiakademik.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AboutScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Tentang Aplikasi",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Prediksi Performa Akademik Mahasiswa",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )

        HorizontalDivider()

        Text(
            text = "Aplikasi ini digunakan untuk memperkirakan " +
                    "nilai semester berikutnya berdasarkan nilai " +
                    "semester sebelumnya."
        )

        InfoItem(
            title = "Algoritma",
            value = "Linear Regression"
        )

        InfoItem(
            title = "Backend",
            value = "Python dan FastAPI"
        )

        InfoItem(
            title = "Frontend",
            value = "Android Kotlin dan Jetpack Compose"
        )

        InfoItem(
            title = "Rentang nilai",
            value = "0 sampai 4"
        )

        InfoItem(
            title = "Target prediksi",
            value = "Semester 2 sampai Semester 6"
        )

        Text(
            text = "Hasil prediksi merupakan estimasi, " +
                    "bukan jaminan nilai akademik.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun InfoItem(
    title: String,
    value: String
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium
        )
    }
}

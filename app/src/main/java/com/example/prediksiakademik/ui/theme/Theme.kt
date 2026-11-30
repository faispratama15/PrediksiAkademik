
package com.example.prediksiakademik.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val AcademicColorScheme = lightColorScheme(

    // Warna utama
    primary = PurplePrimary,
    onPrimary = White,

    secondary = PurpleDark,
    onSecondary = White,

    tertiary = PurpleLight,
    onTertiary = TextDark,

    // Background
    background = BackgroundLight,
    onBackground = TextDark,

    // Surface
    surface = White,
    onSurface = TextDark,

    surfaceVariant = Lavender,
    onSurfaceVariant = TextSecondary,

    // Status
    error = ErrorRed,
    onError = White
)

@Composable
fun PrediksiAkademikTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AcademicColorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}

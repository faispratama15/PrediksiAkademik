
package com.example.prediksiakademik.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val PurpleColorScheme = lightColorScheme(
    primary = PurplePrimary,
    onPrimary = White,

    secondary = PurpleDark,
    onSecondary = White,

    tertiary = LavenderCard,
    onTertiary = TextDark,

    background = BackgroundLight,
    onBackground = TextDark,

    surface = White,
    onSurface = TextDark,

    surfaceVariant = Lavender,
    onSurfaceVariant = TextSecondary,

    error = ErrorRed,
    onError = White
)

@Composable
fun PrediksiAkademikTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = PurpleColorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}

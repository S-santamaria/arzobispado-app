package com.example.arzobispadoapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = MoradoPrincipalOscuro,
    secondary = MoradoSecundarioOscuro,
    tertiary = DoradoDetalleOscuro
)

private val LightColorScheme = lightColorScheme(
    primary = MoradoPrincipal,
    secondary = MoradoSecundario,
    tertiary = DoradoDetalle,
    surfaceVariant = FondoFiltro,
    onPrimary = Color.White
)

/**
 * Tema oficial de la app. OJO: dynamicColor queda en false a propósito —
 * si lo dejamos en true, en Android 12+ Compose toma los colores del fondo
 * de pantalla del dispositivo (Material You) en vez de nuestra paleta, y la
 * app se vería distinta en cada celular/emulador. Eso rompe la consistencia
 * de diseño que pide la pauta.
 */
@Composable
fun ArzobispadoAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

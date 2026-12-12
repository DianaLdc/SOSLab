package com.example.soslab.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Solo tema claro: la app se ve igual en todos los celulares (sin color dinámico)
private val ColoresSOSLab = lightColorScheme(
    primary = Vino,
    onPrimary = Blanco,
    primaryContainer = RosaTarjeta,
    onPrimaryContainer = Vino,
    secondary = Vino,
    onSecondary = Blanco,
    secondaryContainer = RosaTarjeta,
    onSecondaryContainer = Vino,
    background = FondoCrema,
    onBackground = TextoPrincipal,
    surface = FondoCrema,
    onSurface = TextoPrincipal,
    surfaceVariant = RosaTarjeta,
    onSurfaceVariant = TextoSecundario,
    surfaceContainerLow = RosaTarjeta,
    surfaceContainer = RosaTarjeta,
    surfaceContainerHigh = RosaTarjeta,
    surfaceContainerHighest = RosaTarjeta,
    outline = Borde
)

@Composable
fun SOSLabTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ColoresSOSLab,
        typography = Typography,
        content = content
    )
}
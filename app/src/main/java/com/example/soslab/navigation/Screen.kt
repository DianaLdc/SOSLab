package com.example.soslab.navigation

import android.net.Uri

// Rutas de la app: cada pantalla tiene un texto que la identifica en el NavHost
sealed class Screen(val route: String) {

    // Primera vez: explica qué es la app
    object Bienvenida : Screen("bienvenida")

    // Primera vez: explica y pide el permiso de cámara
    object Permisos : Screen("permisos")

    // Pantalla principal
    object Inicio : Screen("inicio")

    // {equipos}: las máquinas escritas en Inicio
    object DescribirFalla : Screen("describir_falla/{equipos}") {
        // Uri.encode evita que caracteres especiales rompan la ruta
        fun crearRuta(equipos: String) = "describir_falla/${Uri.encode(equipos)}"
    }

    // {resumen}: cada máquina con su tipo de falla
    object ReporteEnviado : Screen("reporte_enviado/{resumen}") {
        fun crearRuta(resumen: String) = "reporte_enviado/${Uri.encode(resumen)}"
    }
}
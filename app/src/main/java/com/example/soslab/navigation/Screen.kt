package com.example.soslab.navigation

import android.net.Uri

// Rutas de la app: cada pantalla tiene un texto que la identifica en el NavHost
sealed class Screen(val route: String) {

    // Pantalla inicial
    object Inicio : Screen("inicio")

    // {equipo}: argumento que lleva el equipo escrito en Inicio
    object DescribirFalla : Screen("describir_falla/{equipo}") {
        // Arma la ruta real. Uri.encode evita que caracteres especiales la rompan
        fun crearRuta(equipo: String) = "describir_falla/${Uri.encode(equipo)}"
    }

    // Recibe equipo y falla
    object ReporteEnviado : Screen("reporte_enviado/{equipo}/{falla}") {
        fun crearRuta(equipo: String, falla: String) =
            "reporte_enviado/${Uri.encode(equipo)}/${Uri.encode(falla)}"
    }
}
package com.example.soslab

import android.net.Uri

sealed class Screen(val route: String) {
    object Inicio : Screen("inicio")
    object DescribirFalla : Screen("describir_falla/{equipo}") {
        fun crearRuta(equipo: String) = "describir_falla/${Uri.encode(equipo)}"
    }
    object ReporteEnviado : Screen("reporte_enviado/{equipo}/{falla}") {
        fun crearRuta(equipo: String, falla: String) =
            "reporte_enviado/${Uri.encode(equipo)}/${Uri.encode(falla)}"
    }
}
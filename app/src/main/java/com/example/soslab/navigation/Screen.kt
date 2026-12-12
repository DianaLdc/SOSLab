package com.example.soslab.navigation

import android.net.Uri

sealed class Screen(val route: String) {
    data object Bienvenida : Screen("bienvenida")
    data object Permisos : Screen("permisos")
    data object Inicio : Screen("inicio")
    data object Escaner : Screen("escaner")
    data object DescribirFalla : Screen("describir_falla/{equipo}") {
        fun crearRuta(equipo: String) = "describir_falla/${Uri.encode(equipo)}"
    }
    data object ReporteEnviado : Screen("reporte_enviado/{reporteId}") {
        fun crearRuta(reporteId: Long) = "reporte_enviado/$reporteId"
    }
    data object MisReportes : Screen("mis_reportes")
    data object DetalleReporte : Screen("detalle_reporte/{reporteId}") {
        fun crearRuta(reporteId: Long) = "detalle_reporte/$reporteId"
    }
}

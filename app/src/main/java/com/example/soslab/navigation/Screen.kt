package com.example.soslab.navigation

import android.net.Uri

sealed class Screen(val route: String) {
    data object Bienvenida : Screen("bienvenida")
    data object Permisos : Screen("permisos")
    data object Inicio : Screen("inicio")

    data object Escaner : Screen("escaner/{indice}") {
        fun crearRuta(indice: Int): String = "escaner/$indice"
    }

    data object DescribirFalla : Screen("describir_falla/{equipos}") {
        fun crearRuta(equipos: String): String {
            return "describir_falla/${Uri.encode(equipos)}"
        }
    }

    data object ReporteEnviado : Screen("reporte_enviado/{reporteIds}") {
        fun crearRuta(reporteIds: String): String {
            return "reporte_enviado/${Uri.encode(reporteIds)}"
        }
    }

    data object MisReportes : Screen("mis_reportes")

    data object DetalleReporte : Screen("detalle_reporte/{reporteId}") {
        fun crearRuta(reporteId: Long): String {
            return "detalle_reporte/$reporteId"
        }
    }
}

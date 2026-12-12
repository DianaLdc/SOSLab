package com.example.soslab.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Locale

const val ESTADO_ENVIADO = "Enviado"
const val ESTADO_EN_REVISION = "En revisión"
const val ESTADO_RESUELTO = "Resuelto"
const val ESTADO_REPORTADO_ANTERIORMENTE = "Reportado anteriormente"

@Entity(tableName = "reportes")
data class Reporte(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val laboratorio: String,
    val equipo: String,
    val falla: String,
    val detalle: String = "",
    val fechaHora: Long = System.currentTimeMillis(),
    val estado: String = ESTADO_ENVIADO
)

fun formatearTicket(id: Long): String {
    return String.format(Locale.ROOT, "%03d", id)
}

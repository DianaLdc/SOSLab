package com.example.soslab.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reportes")
data class Reporte(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val equipo: String,
    val falla: String,
    val detalle: String = "",
    val fechaHora: Long = System.currentTimeMillis(),
    val estado: String = "Enviado"
)

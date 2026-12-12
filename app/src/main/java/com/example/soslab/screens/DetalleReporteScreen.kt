package com.example.soslab.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.soslab.data.Reporte
import com.example.soslab.data.formatearTicket
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DetalleReporteScreen(
    reporte: Reporte?,
    onVolver: () -> Unit
) {
    PantallaConBotones(
        botones = {
            Button(
                onClick = onVolver,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(text = "Volver a mis reportes")
            }
        }
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onVolver) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Volver"
                )
            }
            Text(
                text = "Detalle del reporte",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

        if (reporte == null) {
            Text(text = "No se encontró el reporte.")
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Dato("Ticket", "#${formatearTicket(reporte.id)}")
                Dato("Laboratorio", reporte.laboratorio)
                Dato("Equipo", reporte.equipo)
                Dato("Tipo de falla", reporte.falla)
                Dato("Detalle", reporte.detalle.ifBlank { "Sin detalle" })
                Dato(
                    "Fecha y hora",
                    SimpleDateFormat("dd/MM/yyyy · HH:mm", Locale.getDefault())
                        .format(Date(reporte.fechaHora))
                )
                Dato("Estado", reporte.estado)
            }
        }
    }
}

@Composable
private fun Dato(etiqueta: String, valor: String) {
    Column {
        Text(
            text = etiqueta,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = valor,
            fontWeight = FontWeight.Medium
        )
    }
}

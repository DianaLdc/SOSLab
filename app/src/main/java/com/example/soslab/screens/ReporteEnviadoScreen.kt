package com.example.soslab.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.soslab.data.Reporte
import com.example.soslab.ui.theme.VerdeExito
import com.example.soslab.ui.theme.VerdeExitoSuave

@Composable
fun ReporteEnviadoScreen(
    reporte: Reporte?,
    onIrAMisReportes: () -> Unit,
    onNuevoReporte: () -> Unit
) {
    PantallaConBotones(
        botones = {
            Button(onClick = onIrAMisReportes, modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(12.dp)) {
                Text("Ver mis reportes")
            }
            OutlinedButton(onClick = onNuevoReporte, modifier = Modifier.fillMaxWidth().height(48.dp), shape = RoundedCornerShape(12.dp)) {
                Text("Empezar otro reporte")
            }
        },
        centrarContenido = true,
        alineacionHorizontal = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.size(88.dp).clip(CircleShape).background(VerdeExitoSuave),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.Check, contentDescription = null, tint = VerdeExito, modifier = Modifier.size(56.dp))
        }
        Text("Reporte enviado", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
        if (reporte == null) {
            Text("Guardando reporte…", color = MaterialTheme.colorScheme.onSurfaceVariant)
        } else {
            Text("Ticket #${reporte.id}", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text("Un técnico revisará tu reporte pronto.", textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth(), color = MaterialTheme.colorScheme.onSurfaceVariant)
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilaResumen("Equipo", reporte.equipo)
                    FilaResumen("Falla", reporte.falla)
                    if (reporte.detalle.isNotBlank()) FilaResumen("Detalle", reporte.detalle)
                    FilaResumen("Estado", reporte.estado)
                }
            }
        }
    }
}

@Composable
private fun FilaResumen(etiqueta: String, valor: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(etiqueta, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(valor, fontWeight = FontWeight.Medium, modifier = Modifier.padding(start = 12.dp))
    }
}

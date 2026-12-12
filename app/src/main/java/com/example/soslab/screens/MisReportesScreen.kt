package com.example.soslab.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import com.example.soslab.data.ESTADO_ENVIADO
import com.example.soslab.data.ESTADO_EN_REVISION
import com.example.soslab.data.ESTADO_RESUELTO
import com.example.soslab.data.Reporte
import com.example.soslab.data.formatearTicket
import com.example.soslab.ui.theme.VerdeExito
import com.example.soslab.ui.theme.VerdeExitoSuave
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val formatoFecha = SimpleDateFormat("dd/MM/yyyy · HH:mm", Locale.getDefault())
private const val TODOS = "Todos"

private val filtros = listOf(
    TODOS,
    ESTADO_ENVIADO,
    ESTADO_EN_REVISION,
    ESTADO_RESUELTO
)

@Composable
fun MisReportesScreen(
    reportes: List<Reporte>,
    onAbrir: (Long) -> Unit
) {
    var filtroSeleccionado by rememberSaveable { mutableStateOf(TODOS) }

    if (reportes.isEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Mis reportes",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Aún no has enviado reportes.",
                modifier = Modifier.padding(top = 12.dp),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    val reportesFiltrados = if (filtroSeleccionado == TODOS) {
        reportes
    } else {
        reportes.filter { it.estado == filtroSeleccionado }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Mis reportes",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                filtros.forEach { filtro ->
                    FilterChip(
                        selected = filtroSeleccionado == filtro,
                        onClick = { filtroSeleccionado = filtro },
                        label = { Text(text = filtro) }
                    )
                }
            }
        }

        if (reportesFiltrados.isEmpty()) {
            item {
                Text(
                    text = "No hay reportes con el estado “$filtroSeleccionado”.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            }
        } else {
            items(reportesFiltrados, key = { it.id }) { reporte ->
                ReporteCard(
                    reporte = reporte,
                    onAbrir = { onAbrir(reporte.id) }
                )
            }
        }
    }
}

@Composable
private fun ReporteCard(
    reporte: Reporte,
    onAbrir: () -> Unit
) {
    val fondoEstado = if (reporte.estado == ESTADO_ENVIADO) {
        VerdeExitoSuave
    } else {
        MaterialTheme.colorScheme.primaryContainer
    }
    val textoEstado = if (reporte.estado == ESTADO_ENVIADO) {
        VerdeExito
    } else {
        MaterialTheme.colorScheme.onPrimaryContainer
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onAbrir),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Ticket #${formatearTicket(reporte.id)}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = reporte.estado,
                    style = MaterialTheme.typography.labelLarge,
                    color = textoEstado,
                    modifier = Modifier
                        .background(
                            color = fondoEstado,
                            shape = RoundedCornerShape(20.dp)
                        )
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = reporte.equipo,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "Laboratorio ${reporte.laboratorio}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = reporte.falla,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )

            if (reporte.detalle.isNotBlank()) {
                Text(
                    text = reporte.detalle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = formatoFecha.format(Date(reporte.fechaHora)),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

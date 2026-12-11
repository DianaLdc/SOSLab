package com.example.soslab.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextAlign

// Pantalla 3: confirmación del reporte.
@Composable
fun ReporteEnviadoScreen(equipo: String, falla: String, onContinuar: () -> Unit) {
    val rojoUnsa = Color(0xFFC8102E)
    val verdeExito = Color(0xFF16A34A)
    val grisTexto = Color(0xFF6B7280)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        Box(
            modifier = Modifier
                .size(96.dp)
                .clip(CircleShape)
                .background(Color(0xFFDCFCE7)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.CheckCircle,
                contentDescription = "Reporte enviado con éxito",
                tint = verdeExito,
                modifier = Modifier.size(64.dp)
            )
        }

        Text(
            text = "Ticket #0932",
            style = MaterialTheme.typography.titleMedium,
            color = grisTexto
        )

        Text(
            text = "Un técnico revisará tu reporte pronto. Tiempo estimado de atención: 15 a 30 minutos.",
            style = MaterialTheme.typography.bodyMedium,
            color = grisTexto,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        // Resumen del reporte
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilaResumen("Equipo", equipo)
                FilaResumen("Ubicación", "Lab 3 · Fila B")
                FilaResumen("Falla", falla)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onContinuar,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = rojoUnsa)
        ) {
            Text("Continuar")
        }
    }
}

@Composable
private fun FilaResumen(etiqueta: String, valor: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = etiqueta, color = Color(0xFF6B7280))
        Text(text = valor, fontWeight = FontWeight.Medium)
    }
}

@Preview(showBackground = true)
@Composable
fun ReporteEnviadoPreview() {
    MaterialTheme {
        ReporteEnviadoScreen(
            equipo = "PC-14",
            falla = "No enciende",
            onContinuar = { }
        )
    }
}
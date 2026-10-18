package com.example.soslab

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DescribirFallaScreen(
    equipo: String,
    onVolver: () -> Unit,
    onReportar: (String, String) -> Unit
) {
    val rojoUnsa = Color(0xFFC8102E)
    val grisTexto = Color(0xFF6B7280)

    var numeroEquipo by remember { mutableStateOf(equipo.removePrefix("PC-")) }
    var tipoFalla by remember { mutableStateOf("") }
    var detalle by remember { mutableStateOf("") }
    var errorEquipo by remember { mutableStateOf("") }

    val tiposDeFalla = listOf(
        "No enciende",
        "Periférico roto",
        "Pantalla dañada",
        "Otro"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Título + flecha volver
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onVolver) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Volver"
                )
            }
            Text(
                text = "Describir falla",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold
            )
        }

        // Tarjeta del equipo
        Card(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = "Ubicación del equipo",
                    tint = rojoUnsa
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = if (numeroEquipo.isBlank()) "Sin equipo" else "PC-$numeroEquipo",
                        fontWeight = FontWeight.Medium
                    )
                    Text(text = "Laboratorio de cómputo", color = grisTexto)
                }
            }
        }

        // Control 1: número de equipo (solo dígitos, llega prellenado desde Inicio)
        OutlinedTextField(
            value = numeroEquipo,
            onValueChange = { nuevo ->
                numeroEquipo = nuevo.filter { it.isDigit() }
                errorEquipo = ""
            },
            label = { Text("Número de equipo") },
            prefix = { Text("PC-") },
            isError = errorEquipo.isNotEmpty(),
            supportingText = { if (errorEquipo.isNotEmpty()) Text(errorEquipo) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        // Control 2: tipo de falla (RadioButton)
        Text(text = "Tipo de falla", fontWeight = FontWeight.Medium)
        Column {
            tiposDeFalla.forEach { tipo ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .selectable(
                            selected = tipoFalla == tipo,
                            onClick = { tipoFalla = tipo },
                            role = Role.RadioButton
                        )
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(selected = tipoFalla == tipo, onClick = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = tipo)
                }
            }
        }

        // Control 3: detalle opcional
        OutlinedTextField(
            value = detalle,
            onValueChange = { detalle = it },
            label = { Text("Detalle (opcional)") },
            modifier = Modifier.fillMaxWidth()
        )

        // Ayuda mientras el botón está deshabilitado
        if (tipoFalla.isEmpty()) {
            Text(
                text = "Selecciona un tipo de falla para continuar",
                color = grisTexto,
                style = MaterialTheme.typography.bodySmall
            )
        }

        // Acción principal
        Button(
            onClick = {
                if (numeroEquipo.isBlank()) {
                    errorEquipo = "Ingresa el número de equipo"
                } else {
                    onReportar("PC-$numeroEquipo", tipoFalla)
                }
            },
            enabled = tipoFalla.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = rojoUnsa)
        ) {
            Text("Reportar falla")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DescribirFallaPreview() {
    MaterialTheme {
        DescribirFallaScreen(
            equipo = "PC-14",
            onVolver = { },
            onReportar = { _, _ -> }
        )
    }
}
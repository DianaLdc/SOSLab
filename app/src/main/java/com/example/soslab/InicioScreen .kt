package com.example.soslab

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun InicioScreen(onContinuar: (String) -> Unit) {
    val rojoUnsa = Color(0xFFC8102E)
    val grisTexto = Color(0xFF6B7280)

    var numeroEquipo by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "SOS Lab",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.SemiBold,
            color = rojoUnsa
        )
        Text(
            text = "Reporta una falla técnica en el laboratorio de cómputo",
            color = grisTexto
        )

        OutlinedTextField(
            value = numeroEquipo,
            onValueChange = { nuevo ->
                numeroEquipo = nuevo.filter { it.isDigit() }
                error = ""
            },
            label = { Text("Número de equipo") },
            prefix = { Text("PC-") },
            placeholder = { Text("Ej. 14") },
            isError = error.isNotEmpty(),
            supportingText = { if (error.isNotEmpty()) Text(error) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (numeroEquipo.isBlank()) {
                    error = "Ingresa el número de equipo para continuar"
                } else {
                    onContinuar("PC-$numeroEquipo")
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = rojoUnsa)
        ) {
            Text("Continuar")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InicioPreview() {
    MaterialTheme {
        InicioScreen(onContinuar = { })
    }
}
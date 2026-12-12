package com.example.soslab.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.soslab.R
import com.example.soslab.ui.theme.SOSLabTheme

private const val MAX_DIGITOS_EQUIPO = 3

@Composable
fun InicioScreen(
    equipoEscaneado: String = "",
    onEquipoEscaneadoRecibido: () -> Unit = {},
    onContinuar: (String) -> Unit,
    onEscanear: () -> Unit = {}
) {
    var numeroEquipo by rememberSaveable { mutableStateOf("") }
    var mostrarError by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(equipoEscaneado) {
        if (equipoEscaneado.isNotBlank()) {
            numeroEquipo = equipoEscaneado.filter { it.isDigit() }.take(MAX_DIGITOS_EQUIPO)
            mostrarError = false
            onEquipoEscaneadoRecibido()
        }
    }

    PantallaConBotones(
        botones = {
            if (mostrarError) {
                Text(
                    text = "Ingresa el número del equipo para continuar.",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Button(
                onClick = {
                    if (numeroEquipo.isBlank()) mostrarError = true
                    else onContinuar(numeroEquipo)
                },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp)
            ) { Text("Continuar") }
        }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("SOS Lab", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text("Estamos aquí para ayudarte con tu reporte.", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Image(
                painter = painterResource(id = R.drawable.logo_epis),
                contentDescription = "Logo de la Escuela Profesional de Ingeniería de Sistemas",
                contentScale = ContentScale.Fit,
                modifier = Modifier.padding(start = 12.dp).height(56.dp)
            )
        }
        Text(
            text = "Indica el número del equipo que necesita atención.",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyLarge
        )
        OutlinedTextField(
            value = numeroEquipo,
            onValueChange = { valor ->
                numeroEquipo = valor.filter { it.isDigit() }.take(MAX_DIGITOS_EQUIPO)
                mostrarError = false
            },
            label = { Text("Número del equipo") },
            prefix = { Text("PC-") },
            placeholder = { Text("Ej.: 14") },
            supportingText = { Text("Máximo $MAX_DIGITOS_EQUIPO dígitos") },
            isError = mostrarError,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedButton(
            onClick = onEscanear,
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(12.dp)
        ) { Text("Escanear código del equipo") }
    }
}

@Preview(showBackground = true)
@Composable
fun InicioPreview() {
    SOSLabTheme { InicioScreen(onContinuar = {}) }

}

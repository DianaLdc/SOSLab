package com.example.soslab.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.soslab.R

data class MaquinaReportada(
    val numeroLaboratorio: String,
    val numeroMaquina: String
)

private class FormularioMaquina {
    var numeroLaboratorio by mutableStateOf("")
    var numeroMaquina by mutableStateOf("")
}

@Composable
fun InicioScreen(
    onContinuar: (List<MaquinaReportada>) -> Unit,
    onEscanear: (indiceTarjeta: Int) -> Unit = {}
) {
    val rojoUnsa = Color(0xFF5E151D)
    val fondoPantalla = Color(0xFFFFFBFA)
    val fondoTarjeta = Color(0xFFF8EFF0)
    val textoSecundario = Color(0xFF62585A)

    val formularios = remember {
        mutableStateListOf(FormularioMaquina())
    }
    var mensajeError by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondoPantalla)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "SOS Lab",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = rojoUnsa
                )
                Text(
                    text = "Estamos aquí para ayudarte con tu reporte.",
                    color = textoSecundario
                )
            }

            Image(
                painter = painterResource(id = R.drawable.logo_epis),
                contentDescription =
                    "Logo de la Escuela Profesional de Ingeniería de Sistemas",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .padding(start = 12.dp)
                    .height(56.dp)
            )
        }

        Text(
            text = "Cuéntanos qué equipo necesita atención. Puedes reportar más de una falla.",
            color = textoSecundario,
            style = MaterialTheme.typography.bodyLarge
        )

        formularios.forEachIndexed { indice, formulario ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = fondoTarjeta
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Falla ${indice + 1}",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier
                            .background(
                                color = rojoUnsa,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    )

                    Text(
                        text = "Número de laboratorio",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Medium
                    )
                    OutlinedTextField(
                        value = formulario.numeroLaboratorio,
                        onValueChange = { valor ->
                            formulario.numeroLaboratorio =
                                valor.filter { it.isDigit() }
                            mensajeError = ""
                        },
                        placeholder = { Text("Ej.: 3") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = "Número de máquina",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Medium
                    )
                    OutlinedTextField(
                        value = formulario.numeroMaquina,
                        onValueChange = { valor ->
                            formulario.numeroMaquina =
                                valor.filter { it.isDigit() }
                            mensajeError = ""
                        },
                        placeholder = { Text("Ej.: 14") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = "¿Prefieres no escribirlo? Puedes escanear el código de esta máquina.",
                        color = textoSecundario,
                        style = MaterialTheme.typography.bodySmall
                    )

                    OutlinedButton(
                        onClick = { onEscanear(indice) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("▣  Escanear código de la máquina")
                    }
                }
            }
        }

        OutlinedButton(
            onClick = {
                formularios.add(FormularioMaquina())
                mensajeError = ""
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("+  Reportar otra falla", color = rojoUnsa)
        }

        if (mensajeError.isNotEmpty()) {
            Text(
                text = mensajeError,
                color = rojoUnsa,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Button(
            onClick = {
                val incompleto = formularios.indexOfFirst {
                    it.numeroLaboratorio.isBlank() ||
                            it.numeroMaquina.isBlank()
                }

                if (incompleto >= 0) {
                    mensajeError =
                        "Completa el laboratorio y el número de máquina de la Falla ${incompleto + 1}."
                } else {
                    val reportes = formularios.map { formulario ->
                        MaquinaReportada(
                            numeroLaboratorio = formulario.numeroLaboratorio,
                            numeroMaquina = formulario.numeroMaquina
                        )
                    }
                    onContinuar(reportes)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = rojoUnsa
            )
        ) {
            Text("Continuar")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InicioPreview() {
    MaterialTheme {
        InicioScreen(
            onContinuar = {},
            onEscanear = {}
        )
    }
}

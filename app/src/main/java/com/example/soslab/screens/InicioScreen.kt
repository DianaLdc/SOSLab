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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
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

private const val MAX_DIGITOS_LABORATORIO = 2
private const val MAX_DIGITOS_MAQUINA = 3

data class MaquinaReportada(
    val numeroLaboratorio: String,
    val numeroMaquina: String
)

private class FormularioMaquina(laboratorio: String = "", maquina: String = "") {
    var numeroLaboratorio by mutableStateOf(laboratorio)
    var numeroMaquina by mutableStateOf(maquina)
}

// Enseña a Android a guardar las tarjetas para que sobrevivan al girar el celular
private val formulariosSaver = listSaver<SnapshotStateList<FormularioMaquina>, String>(
    save = { lista -> lista.flatMap { listOf(it.numeroLaboratorio, it.numeroMaquina) } },
    restore = { datos ->
        datos.chunked(2).map { FormularioMaquina(it[0], it[1]) }.toMutableStateList()
    }
)

@Composable
fun InicioScreen(
    onContinuar: (List<MaquinaReportada>) -> Unit,
    onEscanear: (indiceTarjeta: Int) -> Unit = {}
) {
    val formularios = rememberSaveable(saver = formulariosSaver) {
        listOf(FormularioMaquina()).toMutableStateList()
    }
    var mensajeError by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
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
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Estamos aquí para ayudarte con tu reporte.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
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
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyLarge
        )

        formularios.forEachIndexed { indice, formulario ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Falla ${indice + 1}",
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier
                                .background(
                                    color = MaterialTheme.colorScheme.primary,
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                        // Permite deshacer una tarjeta agregada por error
                        if (formularios.size > 1) {
                            TextButton(onClick = {
                                formularios.removeAt(indice)
                                mensajeError = ""
                            }) {
                                Text("Quitar")
                            }
                        }
                    }

                    OutlinedTextField(
                        value = formulario.numeroLaboratorio,
                        onValueChange = { valor ->
                            formulario.numeroLaboratorio =
                                valor.filter { it.isDigit() }.take(MAX_DIGITOS_LABORATORIO)
                            mensajeError = ""
                        },
                        label = { Text("Número de laboratorio") },
                        placeholder = { Text("Ej.: 3") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = formulario.numeroMaquina,
                        onValueChange = { valor ->
                            formulario.numeroMaquina =
                                valor.filter { it.isDigit() }.take(MAX_DIGITOS_MAQUINA)
                            mensajeError = ""
                        },
                        label = { Text("Número de máquina") },
                        prefix = { Text("PC-") },
                        placeholder = { Text("Ej.: 14") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = "¿Prefieres no escribirlo? Puedes escanear el código de esta máquina.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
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
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("+  Reportar otra falla")
        }

        if (mensajeError.isNotEmpty()) {
            Text(
                text = mensajeError,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Button(
            onClick = {
                val incompleto = formularios.indexOfFirst {
                    it.numeroLaboratorio.isBlank() || it.numeroMaquina.isBlank()
                }

                if (incompleto >= 0) {
                    mensajeError =
                        "Completa el laboratorio y el número de máquina de la Falla ${incompleto + 1}."
                } else {
                    onContinuar(
                        formularios.map {
                            MaquinaReportada(it.numeroLaboratorio, it.numeroMaquina)
                        }
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Continuar")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InicioPreview() {
    SOSLabTheme {
        InicioScreen(onContinuar = {})
    }
}
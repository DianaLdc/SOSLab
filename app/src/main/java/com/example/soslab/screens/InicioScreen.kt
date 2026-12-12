package com.example.soslab.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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

private const val MAX_DIGITOS_LABORATORIO = 3
private const val MAX_DIGITOS_EQUIPO = 2
private const val MIN_NUMERO_EQUIPO = 1
private const val MAX_NUMERO_EQUIPO = 30

data class MaquinaReportada(
    val numeroLaboratorio: String,
    val numeroMaquina: String
)

private class FormularioMaquina(
    laboratorio: String = "",
    maquina: String = ""
) {
    var numeroLaboratorio by mutableStateOf(laboratorio)
    var numeroMaquina by mutableStateOf(maquina)
}

private val formulariosSaver = listSaver<SnapshotStateList<FormularioMaquina>, String>(
    save = { lista ->
        lista.flatMap { formulario ->
            listOf(formulario.numeroLaboratorio, formulario.numeroMaquina)
        }
    },
    restore = { datos ->
        datos
            .chunked(2)
            .map { valores ->
                FormularioMaquina(
                    laboratorio = valores.getOrElse(0) { "" },
                    maquina = valores.getOrElse(1) { "" }
                )
            }
            .toMutableStateList()
    }
)

@Composable
fun InicioScreen(
    equipoEscaneado: String = "",
    indiceEscaneado: Int = -1,
    onEquipoEscaneadoRecibido: () -> Unit = {},
    onContinuar: (List<MaquinaReportada>) -> Unit,
    onEscanear: (Int) -> Unit = {}
) {
    val formularios = rememberSaveable(saver = formulariosSaver) {
        listOf(FormularioMaquina()).toMutableStateList()
    }
    var mensajeError by rememberSaveable { mutableStateOf("") }

    LaunchedEffect(equipoEscaneado, indiceEscaneado) {
        if (equipoEscaneado.isNotBlank() && indiceEscaneado in formularios.indices) {
            formularios[indiceEscaneado].numeroMaquina = equipoEscaneado
                .filter { it.isDigit() }
                .take(MAX_DIGITOS_EQUIPO)
            mensajeError = ""
            onEquipoEscaneadoRecibido()
        }
    }

    PantallaConBotones(
        botones = {
            if (mensajeError.isNotEmpty()) {
                Text(
                    text = mensajeError,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Button(
                onClick = {
                    val tarjetaInvalida = formularios.indexOfFirst {
                        val numeroEquipo = it.numeroMaquina.toIntOrNull()
                        it.numeroLaboratorio.length != MAX_DIGITOS_LABORATORIO ||
                                numeroEquipo == null ||
                                numeroEquipo !in MIN_NUMERO_EQUIPO..MAX_NUMERO_EQUIPO
                    }

                    if (tarjetaInvalida >= 0) {
                        val formulario = formularios[tarjetaInvalida]
                        val numeroEquipo = formulario.numeroMaquina.toIntOrNull()

                        mensajeError = if (formulario.numeroLaboratorio.length != MAX_DIGITOS_LABORATORIO) {
                            "El laboratorio de la tarjeta ${tarjetaInvalida + 1} debe tener exactamente 3 dígitos. Ejemplo: 200."
                        } else if (numeroEquipo == null || numeroEquipo !in MIN_NUMERO_EQUIPO..MAX_NUMERO_EQUIPO) {
                            "El equipo de la tarjeta ${tarjetaInvalida + 1} debe estar entre 1 y 30."
                        } else {
                            "Revisa los datos de la tarjeta ${tarjetaInvalida + 1}."
                        }
                    } else {
                        onContinuar(
                            formularios.map {
                                MaquinaReportada(
                                    numeroLaboratorio = it.numeroLaboratorio,
                                    numeroMaquina = it.numeroMaquina
                                )
                            }
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(text = "Continuar")
            }
        }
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
                contentDescription = "Logo de la Escuela Profesional de Ingeniería de Sistemas",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .padding(start = 12.dp)
                    .height(56.dp)
            )
        }

        Text(
            text = "Agrega uno o más equipos con fallas.",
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
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Equipo ${indice + 1}",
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

                        if (formularios.size > 1) {
                            TextButton(
                                onClick = {
                                    formularios.removeAt(indice)
                                    mensajeError = ""
                                }
                            ) {
                                Text(text = "Quitar")
                            }
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "Laboratorio",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Medium
                        )

                        OutlinedTextField(
                            value = formulario.numeroLaboratorio,
                            onValueChange = { valor ->
                                formulario.numeroLaboratorio = valor
                                    .filter { it.isDigit() }
                                    .take(MAX_DIGITOS_LABORATORIO)
                                mensajeError = ""
                            },
                            prefix = { Text(text = "LAB-") },
                            placeholder = { Text(text = "Ej.: 300") },
                            supportingText = { Text(text = "Exactamente 3 dígitos") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "Equipo",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Medium
                        )

                        OutlinedTextField(
                            value = formulario.numeroMaquina,
                            onValueChange = { valor ->
                                formulario.numeroMaquina = valor
                                    .filter { it.isDigit() }
                                    .take(MAX_DIGITOS_EQUIPO)
                                    .takeIf { digitos ->
                                        digitos.isEmpty() ||
                                                digitos.toIntOrNull()!! <= MAX_NUMERO_EQUIPO
                                    }
                                    ?: formulario.numeroMaquina
                                mensajeError = ""
                            },
                            prefix = { Text(text = "PC-") },
                            placeholder = { Text(text = "Ej.: 14") },
                            supportingText = { Text(text = "Del 1 al 30") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    OutlinedButton(
                        onClick = { onEscanear(indice) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(text = "Escanear código del equipo")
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
            Text(text = "+  Agregar otro equipo")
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

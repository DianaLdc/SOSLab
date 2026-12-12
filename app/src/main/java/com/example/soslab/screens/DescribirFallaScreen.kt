package com.example.soslab.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.soslab.ui.theme.SOSLabTheme

private const val MAX_DETALLE = 200

private val tiposDeFalla = listOf(
    "No enciende",
    "Se apaga o se reinicia",
    "Equipo lento",
    "No inicia sesión",
    "Pantalla sin imagen",
    "Pantalla dañada",
    "Teclado no funciona",
    "Mouse no funciona",
    "Audio no funciona",
    "Internet no funciona",
    "Puerto USB no funciona",
    "Programa no abre",
    "Otro"
)

data class FallaReportada(
    val maquina: MaquinaReportada,
    val tipo: String,
    val detalle: String = ""
)

@Composable
fun DescribirFallaScreen(
    maquinas: List<MaquinaReportada>,
    onVolver: () -> Unit,
    onReportar: (List<FallaReportada>) -> Unit
) {
    var tipos by rememberSaveable {
        mutableStateOf(ArrayList(List(maquinas.size) { "" }))
    }
    var detalles by rememberSaveable {
        mutableStateOf(ArrayList(List(maquinas.size) { "" }))
    }
    var menuAbierto by rememberSaveable { mutableStateOf(-1) }

    val formularioCompleto = tipos.size == maquinas.size && tipos.all { it.isNotEmpty() }

    PantallaConBotones(
        botones = {
            if (!formularioCompleto) {
                Text(
                    text = "Selecciona una falla en cada tarjeta para continuar.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Button(
                onClick = {
                    onReportar(
                        maquinas.mapIndexed { indice, maquina ->
                            FallaReportada(
                                maquina = maquina,
                                tipo = tipos[indice],
                                detalle = detalles[indice]
                            )
                        }
                    )
                },
                enabled = formularioCompleto,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(text = "Reportar fallas")
            }
        }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = onVolver) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Volver"
                )
            }
            Text(
                text = "Describir fallas",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        maquinas.forEachIndexed { indice, maquina ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "PC-${maquina.numeroMaquina}",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Laboratorio ${maquina.numeroLaboratorio}",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Tipo de falla",
                        fontWeight = FontWeight.Medium
                    )

                    Box(modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = tipos[indice],
                            onValueChange = {},
                            readOnly = true,
                            placeholder = {
                                Text(text = "Selecciona una falla")
                            },
                            trailingIcon = {
                                IconButton(
                                    onClick = {
                                        menuAbierto = if (menuAbierto == indice) -1 else indice
                                    }
                                ) {
                                    Text(text = if (menuAbierto == indice) "▲" else "▼")
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        )

                        DropdownMenu(
                            expanded = menuAbierto == indice,
                            onDismissRequest = {
                                menuAbierto = -1
                            },
                            modifier = Modifier
                                .fillMaxWidth(0.85f)
                                .background(
                                    color = MaterialTheme.colorScheme.surfaceContainer,
                                    shape = RoundedCornerShape(12.dp)
                                )
                        ) {
                            tiposDeFalla.forEach { tipo ->
                                DropdownMenuItem(
                                    text = { Text(text = tipo) },
                                    onClick = {
                                        tipos = ArrayList(tipos).also {
                                            it[indice] = tipo
                                        }
                                        menuAbierto = -1
                                    }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = detalles[indice],
                        onValueChange = { texto ->
                            detalles = ArrayList(detalles).also {
                                it[indice] = texto.take(MAX_DETALLE)
                            }
                        },
                        label = { Text(text = "Detalle (opcional)") },
                        supportingText = {
                            Text(text = "${detalles[indice].length}/$MAX_DETALLE")
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DescribirFallaPreview() {
    SOSLabTheme {
        DescribirFallaScreen(
            maquinas = listOf(MaquinaReportada("200", "14")),
            onVolver = {},
            onReportar = {}
        )
    }
}

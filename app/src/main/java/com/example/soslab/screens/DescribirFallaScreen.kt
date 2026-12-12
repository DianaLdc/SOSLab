package com.example.soslab.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.soslab.ui.theme.SOSLabTheme

private const val MAX_DETALLE = 200

private val tiposDeFalla = listOf(
    "No enciende",
    "Periférico roto",
    "Pantalla dañada",
    "Otro"
)

data class FallaReportada(
    val maquina: MaquinaReportada,
    val tipo: String,
    val detalle: String = ""
)

// Pantalla 2: tipo de falla y detalle de cada máquina
@Composable
fun DescribirFallaScreen(
    maquinas: List<MaquinaReportada>,
    onVolver: () -> Unit,
    onReportar: (List<FallaReportada>) -> Unit
) {
    // Una respuesta por máquina; rememberSaveable las conserva al girar el celular
    var tipos by rememberSaveable { mutableStateOf(ArrayList(List(maquinas.size) { "" })) }
    var detalles by rememberSaveable { mutableStateOf(ArrayList(List(maquinas.size) { "" })) }
    val completo = tipos.all { it.isNotEmpty() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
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
                    // El equipo se corrige volviendo a Inicio con la flecha
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.LocationOn,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "PC-${maquina.numeroMaquina}",
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "Laboratorio ${maquina.numeroLaboratorio}",
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Text(text = "Tipo de falla", fontWeight = FontWeight.Medium)
                    Column {
                        tiposDeFalla.forEach { tipo ->
                            val elegido = tipos[indice] == tipo
                            val elegir = {
                                tipos = ArrayList(tipos).also { it[indice] = tipo }
                            }
                            // Toda la fila es tocable, no solo el círculo
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .selectable(
                                        selected = elegido,
                                        onClick = elegir,
                                        role = Role.RadioButton
                                    ),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(selected = elegido, onClick = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(text = tipo)
                            }
                        }
                    }

                    OutlinedTextField(
                        value = detalles[indice],
                        onValueChange = { nuevo ->
                            detalles = ArrayList(detalles).also {
                                it[indice] = nuevo.take(MAX_DETALLE)
                            }
                        },
                        label = { Text("Detalle (opcional)") },
                        supportingText = { Text("${detalles[indice].length}/$MAX_DETALLE") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        if (!completo) {
            Text(
                text = "Selecciona un tipo de falla en cada equipo para continuar",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Button(
            onClick = {
                onReportar(
                    maquinas.mapIndexed { i, maquina ->
                        FallaReportada(maquina, tipos[i], detalles[i])
                    }
                )
            },
            enabled = completo,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Reportar falla")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DescribirFallaPreview() {
    SOSLabTheme {
        DescribirFallaScreen(
            maquinas = listOf(MaquinaReportada("3", "14")),
            onVolver = { },
            onReportar = { }
        )
    }
}
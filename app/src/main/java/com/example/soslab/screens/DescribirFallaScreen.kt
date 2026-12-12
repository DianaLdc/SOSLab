package com.example.soslab.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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

@Composable
fun DescribirFallaScreen(
    equipo: String,
    onVolver: () -> Unit,
    onReportar: (String, String) -> Unit
) {
    var fallaSeleccionada by rememberSaveable {
        mutableStateOf("")
    }
    var detalle by rememberSaveable {
        mutableStateOf("")
    }

    PantallaConBotones(
        botones = {
            if (fallaSeleccionada.isEmpty()) {
                Text(
                    text = "Selecciona un tipo de falla para continuar.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Button(
                onClick = {
                    onReportar(fallaSeleccionada, detalle)
                },
                enabled = fallaSeleccionada.isNotEmpty(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(text = "Reportar falla")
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
                text = "Describir falla",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Equipo",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "PC-$equipo",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = "Laboratorio de cómputo",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Text(
            text = "Tipo de falla",
            fontWeight = FontWeight.Medium,
            style = MaterialTheme.typography.titleMedium
        )

        Column {
            tiposDeFalla.forEach { tipo ->
                val seleccionado = fallaSeleccionada == tipo

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .selectable(
                            selected = seleccionado,
                            onClick = {
                                fallaSeleccionada = tipo
                            },
                            role = Role.RadioButton
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = seleccionado,
                        onClick = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = tipo)
                }
            }
        }

        OutlinedTextField(
            value = detalle,
            onValueChange = { texto ->
                detalle = texto.take(MAX_DETALLE)
            },
            label = {
                Text(text = "Detalle (opcional)")
            },
            supportingText = {
                Text(text = "${detalle.length}/$MAX_DETALLE")
            },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DescribirFallaPreview() {
    SOSLabTheme {
        DescribirFallaScreen(
            equipo = "14",
            onVolver = {},
            onReportar = { _, _ -> }
        )
    }
}

package com.example.soslab.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Estructura común de las pantallas: el contenido ocupa el espacio disponible y se
// desplaza si no cabe, y los botones quedan siempre pegados abajo.
// - centrarContenido: centra el contenido verticalmente (pantallas con poco contenido)
// - alineacionHorizontal: Start para formularios, CenterHorizontally para mensajes
@Composable
fun PantallaConBotones(
    botones: @Composable ColumnScope.() -> Unit,
    modifier: Modifier = Modifier,
    centrarContenido: Boolean = false,
    alineacionHorizontal: Alignment.Horizontal = Alignment.Start,
    contenido: @Composable ColumnScope.() -> Unit
) {
    Column(modifier = modifier.fillMaxSize()) {

        BoxWithConstraints(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            val alturaDisponible = maxHeight

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    // Con poco contenido, ocupa todo el alto para poder centrarlo
                    .heightIn(min = alturaDisponible)
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalAlignment = alineacionHorizontal,
                verticalArrangement = if (centrarContenido) {
                    Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
                } else {
                    Arrangement.spacedBy(16.dp)
                },
                content = contenido
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
            content = botones
        )
    }
}
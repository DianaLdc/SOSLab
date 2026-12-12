package com.example.soslab.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.soslab.R
import com.example.soslab.ui.theme.SOSLabTheme

// Primera vez, pantalla 1: presenta la app y lleva a la pantalla de permisos
@Composable
fun BienvenidaScreen(onComenzar: () -> Unit) {
    PantallaConBotones(
        botones = {
            Button(
                onClick = onComenzar,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Comenzar")
            }
        },
        centrarContenido = true,
        alineacionHorizontal = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo_epis),
            contentDescription =
                "Logo de la Escuela Profesional de Ingeniería de Sistemas",
            contentScale = ContentScale.Fit,
            modifier = Modifier.height(96.dp)
        )

        Text(
            text = "SOS Lab",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Reporta las fallas de los equipos del laboratorio en pocos pasos.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PasoBienvenida("1", "Indica el laboratorio y la máquina con falla.")
                PasoBienvenida("2", "Cuéntanos qué le pasa al equipo.")
                PasoBienvenida("3", "Recibe la confirmación de tu reporte.")
            }
        }
    }
}

@Composable
private fun PasoBienvenida(numero: String, texto: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = numero,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = texto,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Preview(showBackground = true, device = "id:pixel_5")
@Composable
fun BienvenidaPreview() {
    SOSLabTheme {
        BienvenidaScreen(onComenzar = { })
    }
}
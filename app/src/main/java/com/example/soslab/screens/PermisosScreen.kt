package com.example.soslab.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.soslab.R
import com.example.soslab.ui.theme.SOSLabTheme

// Primera vez, pantalla 2: explica para qué se usa la cámara y pide el permiso.
// Se conceda o no, se llama a onTerminar: la app funciona igual escribiendo el número.
@Composable
fun PermisosScreen(onTerminar: () -> Unit) {
    val context = LocalContext.current

    val lanzadorPermiso = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { _ ->
        onTerminar()
    }

    PantallaConBotones(
        botones = {
            Button(
                onClick = {
                    val yaConcedido = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.CAMERA
                    ) == PackageManager.PERMISSION_GRANTED

                    if (yaConcedido) {
                        onTerminar()
                    } else {
                        lanzadorPermiso.launch(Manifest.permission.CAMERA)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Permitir cámara")
            }

            TextButton(
                onClick = onTerminar,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text("Ahora no")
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
            modifier = Modifier.height(72.dp)
        )

        Text(
            text = "Permiso de cámara",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Para que reportar sea más rápido, SOS Lab puede usar la cámara de tu celular.",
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
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                ExplicacionPermiso(
                    titulo = "Para qué se usa",
                    texto = "Para escanear el código que está en la máquina y completar " +
                            "el número del equipo por ti."
                )
                ExplicacionPermiso(
                    titulo = "Qué no hace",
                    texto = "No se guardan fotos ni videos."
                )
                ExplicacionPermiso(
                    titulo = "Si prefieres no darlo",
                    texto = "Puedes escribir el número a mano. La app funciona igual."
                )
            }
        }
    }
}

@Composable
private fun ExplicacionPermiso(titulo: String, texto: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = titulo,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = texto,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Preview(showBackground = true, device = "id:pixel_5")
@Composable
fun PermisosPreview() {
    SOSLabTheme {
        PermisosScreen(onTerminar = { })
    }
}
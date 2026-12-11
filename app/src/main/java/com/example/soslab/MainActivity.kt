package com.example.soslab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.soslab.ui.theme.SOSLabTheme
import androidx.compose.material3.MaterialTheme
import com.example.soslab.navigation.AppNavigation
import com.example.soslab.navigation.AppNavigation
// Punto de entrada de la app: aquí arranca la interfaz
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // La app se dibuja de borde a borde, también debajo de la barra de estado
        enableEdgeToEdge()
        setContent {
            // Aplica el tema Material 3 y carga el grafo de navegación,
            // que muestra Inicio como primera pantalla
            MaterialTheme {
                AppNavigation()
            }
        }
    }
}

// Ejemplo que trae la plantilla de Android Studio. No se usa en la app
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

// Preview del ejemplo anterior. Tampoco se usa en la app
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SOSLabTheme {
        Greeting("Android")
    }
}
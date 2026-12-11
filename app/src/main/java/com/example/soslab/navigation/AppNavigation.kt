package com.example.soslab.navigation

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.soslab.screens.DescribirFallaScreen
import com.example.soslab.screens.InicioScreen
import com.example.soslab.screens.ReporteEnviadoScreen

// Grafo de navegación: conecta las tres pantallas y decide a dónde va cada evento
@Composable
fun AppNavigation() {
    // Controla la pila de pantallas (navigate avanza, popBackStack retrocede)
    val navController = rememberNavController()

    // Contenedor que muestra la pantalla de la ruta actual
    NavHost(navController = navController, startDestination = Screen.Inicio.route) {

        // Pantalla 1: Inicio. Al continuar, envía el equipo a Describir falla
        composable(Screen.Inicio.route) {
            InicioScreen(
                onContinuar = { reportes ->
                    val equipos = reportes.joinToString(", ") { reporte ->
                        "Lab ${reporte.numeroLaboratorio} · PC-${reporte.numeroMaquina}"
                    }
                    navController.navigate(
                        Screen.DescribirFalla.crearRuta(equipos)
                    )
                }
            )
        }

        // Pantalla 2: Describir falla. Lee el equipo que llega en la ruta
        composable(
            route = Screen.DescribirFalla.route,
            arguments = listOf(navArgument("equipo") { type = NavType.StringType })
        ) { backStackEntry ->
            val equipo = backStackEntry.arguments?.getString("equipo") ?: ""
            DescribirFallaScreen(
                equipo = equipo,
                // La flecha ← quita esta pantalla de la pila y vuelve a Inicio
                onVolver = { navController.popBackStack() },
                // Al reportar, envía equipo y falla a la confirmación
                onReportar = { eq, falla ->
                    navController.navigate(Screen.ReporteEnviado.crearRuta(eq, falla))
                }
            )
        }

        // Pantalla 3: Reporte enviado. Lee equipo y falla
        composable(
            route = Screen.ReporteEnviado.route,
            arguments = listOf(
                navArgument("equipo") { type = NavType.StringType },
                navArgument("falla") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val equipo = backStackEntry.arguments?.getString("equipo") ?: ""
            val falla = backStackEntry.arguments?.getString("falla") ?: ""
            ReporteEnviadoScreen(
                equipo = equipo,
                falla = falla,
                // Vuelve a Inicio y limpia la pila para empezar un reporte nuevo
                onContinuar = {
                    navController.navigate(Screen.Inicio.route) {
                        popUpTo(Screen.Inicio.route) { inclusive = true }
                    }
                }
            )
        }
    }
}

// Preview para probar el flujo completo con Interactive Mode
@Preview(showBackground = true, device = "id:pixel_5")
@Composable
fun AppNavigationPreview() {
    MaterialTheme {
        AppNavigation()
    }
}
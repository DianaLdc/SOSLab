package com.example.soslab.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.soslab.screens.DescribirFallaScreen
import com.example.soslab.screens.FallaReportada
import com.example.soslab.screens.InicioScreen
import com.example.soslab.screens.MaquinaReportada
import com.example.soslab.screens.ReporteEnviadoScreen
import com.example.soslab.ui.theme.SOSLabTheme

// Grafo de navegación: conecta las tres pantallas y decide a dónde va cada evento
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Inicio.route) {

        // Pantalla 1: Inicio. Envía las máquinas como "3-14,2-5" (laboratorio-máquina)
        composable(Screen.Inicio.route) {
            InicioScreen(
                onContinuar = { maquinas ->
                    val equipos = maquinas.joinToString(",") {
                        "${it.numeroLaboratorio}-${it.numeroMaquina}"
                    }
                    navController.navigate(Screen.DescribirFalla.crearRuta(equipos))
                }
            )
        }

        // Pantalla 2: Describir falla, una tarjeta por máquina
        composable(
            route = Screen.DescribirFalla.route,
            arguments = listOf(navArgument("equipos") { type = NavType.StringType })
        ) { backStackEntry ->
            val maquinas = backStackEntry.arguments?.getString("equipos").orEmpty()
                .split(",")
                .map {
                    MaquinaReportada(
                        numeroLaboratorio = it.substringBefore("-"),
                        numeroMaquina = it.substringAfter("-")
                    )
                }
            DescribirFallaScreen(
                maquinas = maquinas,
                onVolver = { navController.popBackStack() },
                onReportar = { fallas ->
                    // Una línea por máquina: laboratorio|máquina|tipo
                    val resumen = fallas.joinToString("\n") {
                        "${it.maquina.numeroLaboratorio}|${it.maquina.numeroMaquina}|${it.tipo}"
                    }
                    navController.navigate(Screen.ReporteEnviado.crearRuta(resumen))
                }
            )
        }

        // Pantalla 3: Reporte enviado
        composable(
            route = Screen.ReporteEnviado.route,
            arguments = listOf(navArgument("resumen") { type = NavType.StringType })
        ) { backStackEntry ->
            val fallas = backStackEntry.arguments?.getString("resumen").orEmpty()
                .split("\n")
                .map { linea ->
                    val partes = linea.split("|")
                    FallaReportada(MaquinaReportada(partes[0], partes[1]), partes[2])
                }
            ReporteEnviadoScreen(
                fallas = fallas,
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
    SOSLabTheme {
        AppNavigation()
    }
}
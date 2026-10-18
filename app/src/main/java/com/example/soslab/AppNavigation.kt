package com.example.soslab

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Inicio.route) {

        composable(Screen.Inicio.route) {
            InicioScreen(
                onContinuar = { equipo ->
                    navController.navigate(Screen.DescribirFalla.crearRuta(equipo))
                }
            )
        }

        composable(
            route = Screen.DescribirFalla.route,
            arguments = listOf(navArgument("equipo") { type = NavType.StringType })
        ) { backStackEntry ->
            val equipo = backStackEntry.arguments?.getString("equipo") ?: ""
            DescribirFallaScreen(
                equipo = equipo,
                onVolver = { navController.popBackStack() },
                onReportar = { eq, falla ->
                    navController.navigate(Screen.ReporteEnviado.crearRuta(eq, falla))
                }
            )
        }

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
                onContinuar = {
                    navController.navigate(Screen.Inicio.route) {
                        popUpTo(Screen.Inicio.route) { inclusive = true }
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true, device = "id:pixel_5")
@Composable
fun AppNavigationPreview() {
    MaterialTheme {
        AppNavigation()
    }
}
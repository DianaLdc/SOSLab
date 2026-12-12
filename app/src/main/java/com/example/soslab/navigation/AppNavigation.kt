package com.example.soslab.navigation

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.soslab.data.AppDatabase
import com.example.soslab.data.Reporte
import com.example.soslab.screens.BienvenidaScreen
import com.example.soslab.screens.DescribirFallaScreen
import com.example.soslab.screens.DetalleReporteScreen
import com.example.soslab.screens.EscanerScreen
import com.example.soslab.screens.InicioScreen
import com.example.soslab.screens.MisReportesScreen
import com.example.soslab.screens.PermisosScreen
import com.example.soslab.screens.ReporteEnviadoScreen
import com.example.soslab.ui.theme.SOSLabTheme
import kotlinx.coroutines.launch

private const val PREFERENCIAS = "soslab"
private const val CLAVE_PRIMER_USO = "primer_uso_completado"
private const val CLAVE_EQUIPO_ESCANEADO = "equipo_escaneado"

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val database = remember { AppDatabase.obtener(context) }
    val scope = rememberCoroutineScope()
    val enVistaPrevia = LocalInspectionMode.current
    val preferencias = remember {
        context.getSharedPreferences(PREFERENCIAS, Context.MODE_PRIVATE)
    }
    val destinoInicial: String = remember {
        if (enVistaPrevia || preferencias.getBoolean(CLAVE_PRIMER_USO, false)) {
            Screen.Inicio.route
        } else {
            Screen.Bienvenida.route
        }
    }
    val entradaActual by navController.currentBackStackEntryAsState()
    val rutaActual: String? = entradaActual?.destination?.route
    val mostrarBarra: Boolean =
        rutaActual == Screen.Inicio.route || rutaActual == Screen.MisReportes.route

    val estadoEquipoEscaneado = navController.currentBackStackEntry
        ?.savedStateHandle
        ?.getStateFlow<String>(CLAVE_EQUIPO_ESCANEADO, "")
        ?.collectAsState()
    val equipoEscaneado: String = estadoEquipoEscaneado?.value ?: ""

    Scaffold(
        bottomBar = {
            if (mostrarBarra) {
                NavigationBar {
                    NavigationBarItem(
                        selected = rutaActual == Screen.Inicio.route,
                        onClick = {
                            navController.navigate(Screen.Inicio.route) {
                                popUpTo(Screen.Inicio.route) { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        icon = { Text("＋") },
                        label = { Text("Reportar") }
                    )
                    NavigationBarItem(
                        selected = rutaActual == Screen.MisReportes.route,
                        onClick = {
                            navController.navigate(Screen.MisReportes.route) {
                                launchSingleTop = true
                            }
                        },
                        icon = { Text("☷") },
                        label = { Text("Mis reportes") }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            NavHost(
                navController = navController,
                startDestination = destinoInicial
            ) {
                composable(Screen.Bienvenida.route) {
                    BienvenidaScreen(
                        onComenzar = {
                            navController.navigate(Screen.Permisos.route)
                        }
                    )
                }

                composable(Screen.Permisos.route) {
                    PermisosScreen(
                        onTerminar = {
                            preferencias.edit()
                                .putBoolean(CLAVE_PRIMER_USO, true)
                                .apply()
                            navController.navigate(Screen.Inicio.route) {
                                popUpTo(Screen.Bienvenida.route) { inclusive = true }
                            }
                        }
                    )
                }

                composable(Screen.Inicio.route) {
                    InicioScreen(
                        equipoEscaneado = equipoEscaneado,
                        onEquipoEscaneadoRecibido = {
                            entradaActual?.savedStateHandle?.set(
                                CLAVE_EQUIPO_ESCANEADO,
                                ""
                            )
                        },
                        onContinuar = { equipo: String ->
                            navController.navigate(
                                Screen.DescribirFalla.crearRuta(equipo)
                            )
                        },
                        onEscanear = {
                            navController.navigate(Screen.Escaner.route)
                        }
                    )
                }

                composable(Screen.Escaner.route) {
                    EscanerScreen(
                        onCodigoLeido = { equipo: String ->
                            navController.previousBackStackEntry
                                ?.savedStateHandle
                                ?.set(CLAVE_EQUIPO_ESCANEADO, equipo)
                            navController.popBackStack()
                        },
                        onCerrar = {
                            navController.popBackStack()
                        }
                    )
                }

                composable(
                    route = Screen.DescribirFalla.route,
                    arguments = listOf(
                        navArgument("equipo") { type = NavType.StringType }
                    )
                ) { backStackEntry ->
                    val equipo: String = backStackEntry.arguments
                        ?.getString("equipo")
                        .orEmpty()

                    DescribirFallaScreen(
                        equipo = equipo,
                        onVolver = {
                            navController.popBackStack()
                        },
                        onReportar = { falla: String, detalle: String ->
                            scope.launch {
                                val id: Long = database.reporteDao().insertar(
                                    Reporte(
                                        equipo = "PC-$equipo",
                                        falla = falla,
                                        detalle = detalle
                                    )
                                )
                                navController.navigate(
                                    Screen.ReporteEnviado.crearRuta(id)
                                ) {
                                    popUpTo(Screen.Inicio.route) {
                                        inclusive = false
                                    }
                                }
                            }
                        }
                    )
                }

                composable(
                    route = Screen.ReporteEnviado.route,
                    arguments = listOf(
                        navArgument("reporteId") { type = NavType.LongType }
                    )
                ) { backStackEntry ->
                    val id: Long = backStackEntry.arguments?.getLong("reporteId") ?: 0L
                    val reporte: Reporte? by database.reporteDao()
                        .observarPorId(id)
                        .collectAsState(initial = null)

                    BackHandler {
                        navController.navigate(Screen.Inicio.route) {
                            popUpTo(Screen.Inicio.route) { inclusive = true }
                        }
                    }

                    ReporteEnviadoScreen(
                        reporte = reporte,
                        onIrAMisReportes = {
                            navController.navigate(Screen.MisReportes.route)
                        },
                        onNuevoReporte = {
                            navController.navigate(Screen.Inicio.route) {
                                popUpTo(Screen.Inicio.route) { inclusive = true }
                            }
                        }
                    )
                }

                composable(Screen.MisReportes.route) {
                    val reportes: List<Reporte> by database.reporteDao()
                        .observarTodos()
                        .collectAsState(initial = emptyList<Reporte>())

                    MisReportesScreen(
                        reportes = reportes,
                        onAbrir = { id: Long ->
                            navController.navigate(
                                Screen.DetalleReporte.crearRuta(id)
                            )
                        }
                    )
                }

                composable(
                    route = Screen.DetalleReporte.route,
                    arguments = listOf(
                        navArgument("reporteId") { type = NavType.LongType }
                    )
                ) { backStackEntry ->
                    val id: Long = backStackEntry.arguments?.getLong("reporteId") ?: 0L
                    val reporte: Reporte? by database.reporteDao()
                        .observarPorId(id)
                        .collectAsState(initial = null)

                    DetalleReporteScreen(
                        reporte = reporte,
                        onVolver = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppNavigationPreview() {
    SOSLabTheme {
        AppNavigation()
    }
}

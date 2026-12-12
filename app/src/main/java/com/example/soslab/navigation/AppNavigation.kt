package com.example.soslab.navigation

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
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
import com.example.soslab.data.ESTADO_ENVIADO
import com.example.soslab.screens.BienvenidaScreen
import com.example.soslab.screens.DescribirFallaScreen
import com.example.soslab.screens.DetalleReporteScreen
import com.example.soslab.screens.EscanerScreen
import com.example.soslab.screens.InicioScreen
import com.example.soslab.screens.MaquinaReportada
import com.example.soslab.screens.MisReportesScreen
import com.example.soslab.screens.PermisosScreen
import com.example.soslab.screens.ReporteEnviadoScreen
import com.example.soslab.ui.theme.SOSLabTheme
import kotlinx.coroutines.launch

private const val PREFERENCIAS = "soslab"
private const val CLAVE_PRIMER_USO = "primer_uso_completado"
private const val CLAVE_EQUIPO_ESCANEADO = "equipo_escaneado"
private const val CLAVE_INDICE_ESCANEADO = "indice_escaneado"

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val database = remember { AppDatabase.obtener(context) }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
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
    val mostrarBarra = rutaActual == Screen.Inicio.route || rutaActual == Screen.MisReportes.route

    val estadoEquipo = navController.currentBackStackEntry
        ?.savedStateHandle
        ?.getStateFlow<String>(CLAVE_EQUIPO_ESCANEADO, "")
        ?.collectAsState()
    val estadoIndice = navController.currentBackStackEntry
        ?.savedStateHandle
        ?.getStateFlow<Int>(CLAVE_INDICE_ESCANEADO, -1)
        ?.collectAsState()
    val equipoEscaneado = estadoEquipo?.value ?: ""
    val indiceEscaneado = estadoIndice?.value ?: -1

    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                snackbar = { snackbarData ->
                    Snackbar(
                        snackbarData = snackbarData,
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                        contentColor = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            )
        },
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
                        icon = { Text(text = "＋") },
                        label = { Text(text = "Reportar") }
                    )
                    NavigationBarItem(
                        selected = rutaActual == Screen.MisReportes.route,
                        onClick = {
                            navController.navigate(Screen.MisReportes.route) {
                                launchSingleTop = true
                            }
                        },
                        icon = { Text(text = "☷") },
                        label = { Text(text = "Mis reportes") }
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
                    BienvenidaScreen {
                        navController.navigate(Screen.Permisos.route)
                    }
                }

                composable(Screen.Permisos.route) {
                    PermisosScreen {
                        preferencias.edit()
                            .putBoolean(CLAVE_PRIMER_USO, true)
                            .apply()
                        navController.navigate(Screen.Inicio.route) {
                            popUpTo(Screen.Bienvenida.route) { inclusive = true }
                        }
                    }
                }

                composable(Screen.Inicio.route) {
                    InicioScreen(
                        equipoEscaneado = equipoEscaneado,
                        indiceEscaneado = indiceEscaneado,
                        onEquipoEscaneadoRecibido = {
                            entradaActual?.savedStateHandle?.set(CLAVE_EQUIPO_ESCANEADO, "")
                            entradaActual?.savedStateHandle?.set(CLAVE_INDICE_ESCANEADO, -1)
                        },
                        onContinuar = { maquinas: List<MaquinaReportada> ->
                            val equipos = maquinas.joinToString(",") {
                                "${it.numeroLaboratorio}-${it.numeroMaquina}"
                            }
                            navController.navigate(
                                Screen.DescribirFalla.crearRuta(equipos)
                            )
                        },
                        onEscanear = { indice: Int ->
                            navController.navigate(Screen.Escaner.crearRuta(indice))
                        }
                    )
                }

                composable(
                    route = Screen.Escaner.route,
                    arguments = listOf(
                        navArgument("indice") { type = NavType.IntType }
                    )
                ) { backStackEntry ->
                    EscanerScreen(
                        onCodigoLeido = { equipo: String ->
                            navController.previousBackStackEntry?.savedStateHandle?.set(
                                CLAVE_EQUIPO_ESCANEADO,
                                equipo
                            )
                            navController.previousBackStackEntry?.savedStateHandle?.set(
                                CLAVE_INDICE_ESCANEADO,
                                backStackEntry.arguments?.getInt("indice") ?: -1
                            )
                            navController.popBackStack()
                        },
                        onCerrar = { navController.popBackStack() }
                    )
                }

                composable(
                    route = Screen.DescribirFalla.route,
                    arguments = listOf(
                        navArgument("equipos") { type = NavType.StringType }
                    )
                ) { backStackEntry ->
                    val equiposTexto = backStackEntry.arguments
                        ?.getString("equipos")
                        .orEmpty()
                    val maquinas = equiposTexto
                        .split(",")
                        .filter { it.contains("-") }
                        .map { equipo ->
                            MaquinaReportada(
                                numeroLaboratorio = equipo.substringBefore("-"),
                                numeroMaquina = equipo.substringAfter("-")
                            )
                        }

                    DescribirFallaScreen(
                        maquinas = maquinas,
                        onVolver = { navController.popBackStack() },
                        onReportar = { fallas ->
                            scope.launch {
                                val clavesDelFormulario = fallas.map { falla ->
                                    listOf(
                                        falla.maquina.numeroLaboratorio,
                                        "PC-${falla.maquina.numeroMaquina}",
                                        falla.tipo,
                                        falla.detalle
                                    ).joinToString("|")
                                }
                                val hayDuplicadoEnFormulario =
                                    clavesDelFormulario.toSet().size != clavesDelFormulario.size
                                val hayDuplicadoGuardado = fallas.any { falla ->
                                    database.reporteDao().contarReporteIgual(
                                        laboratorio = falla.maquina.numeroLaboratorio,
                                        equipo = "PC-${falla.maquina.numeroMaquina}",
                                        falla = falla.tipo,
                                        detalle = falla.detalle
                                    ) > 0
                                }

                                if (hayDuplicadoEnFormulario || hayDuplicadoGuardado) {
                                    snackbarHostState.showSnackbar(
                                        message = "No se envió: ya existe un reporte exactamente igual."
                                    )
                                    return@launch
                                }

                                val ids = fallas.map { falla ->
                                    database.reporteDao().insertar(
                                        Reporte(
                                            laboratorio = falla.maquina.numeroLaboratorio,
                                            equipo = "PC-${falla.maquina.numeroMaquina}",
                                            falla = falla.tipo,
                                            detalle = falla.detalle,
                                            estado = ESTADO_ENVIADO
                                        )
                                    )
                                }
                                navController.navigate(
                                    Screen.ReporteEnviado.crearRuta(ids.joinToString(","))
                                ) {
                                    popUpTo(Screen.Inicio.route) { inclusive = false }
                                }
                            }
                        }
                    )
                }

                composable(
                    route = Screen.ReporteEnviado.route,
                    arguments = listOf(
                        navArgument("reporteIds") { type = NavType.StringType }
                    )
                ) { backStackEntry ->
                    val ids = backStackEntry.arguments
                        ?.getString("reporteIds")
                        .orEmpty()
                        .split(",")
                        .mapNotNull { it.toLongOrNull() }
                    val reportes: List<Reporte> by database.reporteDao()
                        .observarPorIds(ids)
                        .collectAsState(initial = emptyList<Reporte>())

                    BackHandler {
                        navController.navigate(Screen.Inicio.route) {
                            popUpTo(Screen.Inicio.route) { inclusive = true }
                        }
                    }

                    ReporteEnviadoScreen(
                        reportes = reportes,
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
                            navController.navigate(Screen.DetalleReporte.crearRuta(id))
                        }
                    )
                }

                composable(
                    route = Screen.DetalleReporte.route,
                    arguments = listOf(
                        navArgument("reporteId") { type = NavType.LongType }
                    )
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getLong("reporteId") ?: 0L
                    val reporte: Reporte? by database.reporteDao()
                        .observarPorId(id)
                        .collectAsState(initial = null)
                    DetalleReporteScreen(
                        reporte = reporte,
                        onVolver = { navController.popBackStack() }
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

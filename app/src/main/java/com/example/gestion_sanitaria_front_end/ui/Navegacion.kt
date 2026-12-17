package com.example.gestion_sanitaria_front_end.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

/** Rutas de navegación de la app. */
object Rutas {
    const val HOME = "home"
    const val LOGIN = "login"
    const val LISTAR = "listar_enfermeros"
    const val BUSCAR = "buscar_enfermeros"
    const val REGISTRO = "registro"
}

/**
 * Grafo de navegación:
 *   Home <-> Login, Home <-> Listar enfermeros, Home <-> Búsqueda.
 * Todas las pantallas comparten un mismo NurseViewModel, que obtiene los datos del back-end.
 */
@Composable
fun Navegacion(modifier: Modifier = Modifier, viewModel: NurseViewModel = viewModel()) {
    val navController = rememberNavController()
    val volver: () -> Unit = { navController.popBackStack() }

    NavHost(navController = navController, startDestination = Rutas.HOME, modifier = modifier) {
        composable(Rutas.HOME) {
            HomeScreen(
                // Al ir a login o búsqueda se borra el resultado del intento anterior
                onIrLogin = {
                    viewModel.reiniciarLogin()
                    navController.navigate(Rutas.LOGIN)
                },
                onIrListar = { navController.navigate(Rutas.LISTAR) },
                onIrBuscar = {
                    viewModel.limpiarBusqueda()
                    navController.navigate(Rutas.BUSCAR)
                },
                onIrRegistro = {
                    viewModel.reiniciarRegistro()
                    navController.navigate(Rutas.REGISTRO)
                }

            )
        }
        composable(Rutas.LOGIN) {
            LoginScreen(
                estado = viewModel.estadoLogin,
                onEntrar = viewModel::login,
                onCambioCampos = viewModel::reiniciarLogin,
                onVolver = volver
            )
        }

        composable(Rutas.REGISTRO) {
            RegistroScreen(
                estado = viewModel.estadoRegistro,
                onRegistrar = viewModel::registrarEnfermero,
                onCambioCampos = viewModel::reiniciarRegistro,
                onVolver = volver
            )
        }

        composable(Rutas.LISTAR) {
            // Se piden los enfermeros al back-end cada vez que se abre la lista
            LaunchedEffect(Unit) { viewModel.cargarEnfermeros() }
            ListaEnfermerosScreen(
                enfermeros = viewModel.enfermeros,
                cargando = viewModel.cargandoLista,
                error = viewModel.errorLista,
                onReintentar = viewModel::cargarEnfermeros,
                onVolver = volver
            )
        }
        composable(Rutas.BUSCAR) {
            BusquedaScreen(
                estado = viewModel.estadoBusqueda,
                onBuscar = viewModel::buscar,
                onVolver = volver
            )
        }
    }
}

package com.example.gestion_sanitaria_front_end.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

/** Rutas de navegación de la app. */
object Rutas {
    const val HOME = "home"
    const val LOGIN = "login"
    const val LISTAR = "listar_enfermeros"
    const val BUSCAR = "buscar_enfermeros"
}

/**
 * Grafo de navegación:
 *   Home <-> Login, Home <-> Listar enfermeros, Home <-> Búsqueda.
 * Cada pantalla recibe un callback onVolver para regresar a Home.
 */
@Composable
fun Navegacion(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val volver: () -> Unit = { navController.popBackStack() }

    NavHost(navController = navController, startDestination = Rutas.HOME, modifier = modifier) {
        composable(Rutas.HOME) {
            HomeScreen(
                onIrLogin = { navController.navigate(Rutas.LOGIN) },
                onIrListar = { navController.navigate(Rutas.LISTAR) },
                onIrBuscar = { navController.navigate(Rutas.BUSCAR) }
            )
        }
        composable(Rutas.LOGIN) { LoginScreen(onVolver = volver) }
        composable(Rutas.LISTAR) { ListaEnfermerosScreen(onVolver = volver) }
        composable(Rutas.BUSCAR) { BusquedaScreen(onVolver = volver) }
    }
}

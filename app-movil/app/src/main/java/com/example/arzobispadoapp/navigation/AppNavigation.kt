package com.example.arzobispadoapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.arzobispadoapp.model.RolUsuario
import com.example.arzobispadoapp.view.CatalogoScreen
import com.example.arzobispadoapp.view.CrearRutaScreen
import com.example.arzobispadoapp.view.DetalleTemploScreen
import com.example.arzobispadoapp.view.EscanerQRScreen
import com.example.arzobispadoapp.view.EventosScreen
import com.example.arzobispadoapp.view.FavoritosScreen
import com.example.arzobispadoapp.view.HomeEncargadoScreen
import com.example.arzobispadoapp.view.HomeScreen
import com.example.arzobispadoapp.view.LoginScreen
import com.example.arzobispadoapp.view.MapaScreen
import com.example.arzobispadoapp.view.MiRecintoScreen
import com.example.arzobispadoapp.view.PlanificarVisitaScreen
import com.example.arzobispadoapp.view.RegistroTemploScreen
import com.example.arzobispadoapp.view.RutasScreen
import com.example.arzobispadoapp.viewmodel.EventoViewModel
import com.example.arzobispadoapp.viewmodel.SesionViewModel
import com.example.arzobispadoapp.viewmodel.TemploViewModel
import com.example.arzobispadoapp.viewmodel.VisitaViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val temploViewModel: TemploViewModel = viewModel()
    val eventoViewModel: EventoViewModel = viewModel()
    val sesionViewModel: SesionViewModel = viewModel()
    val visitaViewModel: VisitaViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = { usuarioValidado ->
                    sesionViewModel.iniciarSesion(usuarioValidado)
                    // Bifurcación por perfil: el Encargado tiene su propio panel.
                    val destino = if (usuarioValidado.rol == RolUsuario.ENCARGADO) {
                        Screen.HomeEncargado.route
                    } else {
                        Screen.Home.route
                    }
                    navController.navigate(destino) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            val usuario = sesionViewModel.usuarioActual.value
            HomeScreen(
                rol = usuario?.rol ?: RolUsuario.TURISTA,
                nombreUsuario = usuario?.nombreCompleto ?: "",
                onNavigateToCatalogo = { navController.navigate(Screen.Catalogo.route) },
                onNavigateToEscanearQR = { navController.navigate(Screen.EscanearQR.route) },
                onNavigateToRutas = { navController.navigate(Screen.Rutas.route) },
                onNavigateToEventos = { navController.navigate(Screen.Eventos.route) },
                onNavigateToMapa = { navController.navigate(Screen.Mapa.route) },
                onNavigateToFavoritos = { navController.navigate(Screen.Favoritos.route) },
                onCerrarSesion = {
                    sesionViewModel.cerrarSesion()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.HomeEncargado.route) {
            val usuario = sesionViewModel.usuarioActual.value
            HomeEncargadoScreen(
                nombreUsuario = usuario?.nombreCompleto ?: "",
                onNavigateToMiRecinto = { navController.navigate(Screen.MiRecinto.route) },
                onNavigateToEventos = { navController.navigate(Screen.Eventos.route) },
                onNavigateToRegistroTemplo = { navController.navigate(Screen.RegistroTemplo.route) },
                onCerrarSesion = {
                    sesionViewModel.cerrarSesion()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Catalogo.route) {
            CatalogoScreen(
                viewModel = temploViewModel,
                onTemploClick = { id -> navController.navigate(Screen.DetalleTemplo.crearRuta(id)) },
                onEscanearQRClick = { navController.navigate(Screen.EscanearQR.route) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.DetalleTemplo.route,
            arguments = listOf(navArgument("temploId") { type = NavType.IntType })
        ) { backStackEntry ->
            val temploId = backStackEntry.arguments?.getInt("temploId") ?: -1
            DetalleTemploScreen(
                temploId = temploId,
                viewModel = temploViewModel,
                eventoViewModel = eventoViewModel,
                onNavigateToPlanificarVisita = { id ->
                    navController.navigate(Screen.PlanificarVisita.crearRuta(id))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.RegistroTemplo.route) {
            RegistroTemploScreen(
                viewModel = temploViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.EscanearQR.route) {
            EscanerQRScreen(
                onResultadoQR = { resultado ->
                    // Procesa el resultado o navega
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Rutas.route) {
            RutasScreen(
                onNavigateToCrearRuta = { navController.navigate(Screen.CrearRuta.route) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.CrearRuta.route) {
            CrearRutaScreen(
                temploViewModel = temploViewModel,
                onRutaCreada = { navController.popBackStack() },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Eventos.route) {
            val usuario = sesionViewModel.usuarioActual.value
            EventosScreen(
                rol = usuario?.rol ?: RolUsuario.TURISTA,
                viewModel = eventoViewModel,
                onNavigateToPlanificarVisita = { id ->
                    navController.navigate(Screen.PlanificarVisita.crearRuta(id))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.MiRecinto.route) {
            val usuario = sesionViewModel.usuarioActual.value
            val temploId = usuario?.temploAsignadoId ?: -1
            MiRecintoScreen(
                temploId = temploId,
                viewModel = temploViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.PlanificarVisita.route,
            arguments = listOf(navArgument("temploId") { type = NavType.IntType })
        ) { backStackEntry ->
            val temploId = backStackEntry.arguments?.getInt("temploId") ?: -1
            PlanificarVisitaScreen(
                temploId = temploId,
                temploViewModel = temploViewModel,
                visitaViewModel = visitaViewModel,
                onVisitaAgendada = { navController.popBackStack() },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Mapa.route) {
            MapaScreen(
                viewModel = temploViewModel,
                onTemploClick = { id -> navController.navigate(Screen.DetalleTemplo.crearRuta(id)) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Favoritos.route) {
            FavoritosScreen(
                viewModel = temploViewModel,
                onTemploClick = { id -> navController.navigate(Screen.DetalleTemplo.crearRuta(id)) },
                onBack = { navController.popBackStack() }
            )
        }
    }
}

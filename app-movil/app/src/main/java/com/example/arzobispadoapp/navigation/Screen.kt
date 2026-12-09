package com.example.arzobispadoapp.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Home : Screen("home")
    object HomeEncargado : Screen("home_encargado")
    object Catalogo : Screen("catalogo")
    object DetalleTemplo : Screen("detalle_templo/{temploId}") {
        fun crearRuta(temploId: Int) = "detalle_templo/$temploId"
    }
    object RegistroTemplo : Screen("registro_templo")
    object EscanearQR : Screen("escanear_qr")
    object Rutas : Screen("rutas")
    object CrearRuta : Screen("crear_ruta")
    object Eventos : Screen("eventos")
    object MiRecinto : Screen("mi_recinto")
    object PlanificarVisita : Screen("planificar_visita/{temploId}") {
        fun crearRuta(temploId: Int) = "planificar_visita/$temploId"
    }
    object Mapa : Screen("mapa")
    object Favoritos : Screen("favoritos")
}

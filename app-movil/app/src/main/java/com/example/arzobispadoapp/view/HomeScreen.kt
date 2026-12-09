package com.example.arzobispadoapp.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.arzobispadoapp.model.RolUsuario

/**
 * Home compartido por los perfiles TURISTA y COLEGIO: el flujo del documento
 * es el mismo para ambos, solo cambia el texto de "Rutas" hacia algo más
 * orientado a salida pedagógica cuando el usuario es un colegio.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    rol: RolUsuario,
    nombreUsuario: String,
    onNavigateToCatalogo: () -> Unit,
    onNavigateToEscanearQR: () -> Unit = {},
    onNavigateToRutas: () -> Unit = {},
    onNavigateToEventos: () -> Unit = {},
    onNavigateToMapa: () -> Unit = {},
    onNavigateToFavoritos: () -> Unit = {},
    onCerrarSesion: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Hola, $nombreUsuario") },
                actions = {
                    TextButton(onClick = onCerrarSesion) { Text("Salir") }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = onNavigateToCatalogo,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ver Catálogo de Templos")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onNavigateToRutas,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (rol == RolUsuario.COLEGIO) "Planificar Salida Pedagógica" else "Rutas Culturales")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onNavigateToEventos,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Eventos Culturales")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onNavigateToEscanearQR,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Escanear Código QR")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onNavigateToMapa,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Mapa y GPS de la Red Patrimonial")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onNavigateToFavoritos,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Mis Favoritos")
            }
        }
    }
}

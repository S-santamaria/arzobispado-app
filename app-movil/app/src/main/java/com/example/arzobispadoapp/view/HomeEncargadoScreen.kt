package com.example.arzobispadoapp.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Panel del perfil ENCARGADO. Según el documento: "LOGIN ENCARGADO -> MI RECINTO"
 * con acceso a Estado, Horarios y Eventos de su propio recinto.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeEncargadoScreen(
    nombreUsuario: String,
    onNavigateToMiRecinto: () -> Unit,
    onNavigateToEventos: () -> Unit,
    onNavigateToRegistroTemplo: () -> Unit,
    onCerrarSesion: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Panel Encargado - $nombreUsuario") },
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
                onClick = onNavigateToMiRecinto,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Mi Recinto (Estado / Horarios)")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onNavigateToEventos,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Administrar Eventos")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onNavigateToRegistroTemplo,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Registrar Nuevo Templo")
            }
        }
    }
}

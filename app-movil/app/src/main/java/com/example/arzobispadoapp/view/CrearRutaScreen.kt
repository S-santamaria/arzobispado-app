package com.example.arzobispadoapp.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.arzobispadoapp.data.RepositorioDatos
import androidx.compose.ui.platform.LocalContext
import com.example.arzobispadoapp.viewmodel.TemploViewModel
import kotlinx.coroutines.launch

/**
 * Caso: el usuario selecciona varios recintos y arma una ruta patrimonial con
 * paradas ordenadas y tiempo estimado (según cantidad de paradas elegidas).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrearRutaScreen(
    temploViewModel: TemploViewModel,
    onRutaCreada: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val templos = temploViewModel.listaTemplos

    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    // Mantiene el orden de selección: es el orden en que se recorrerán las paradas.
    val seleccionados = remember { mutableStateListOf<Int>() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Armar Ruta Patrimonial") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("< Volver") }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = titulo,
                onValueChange = { titulo = it },
                label = { Text("Título de la ruta") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Selecciona los recintos, en el orden que quieras visitarlos:",
                style = MaterialTheme.typography.titleSmall
            )
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(modifier = Modifier.weight(1f)) {
                items(templos) { templo ->
                    val posicion = seleccionados.indexOf(templo.id)
                    val marcado = posicion >= 0
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = marcado,
                            onCheckedChange = { marcar ->
                                if (marcar) {
                                    if (!seleccionados.contains(templo.id)) seleccionados.add(templo.id)
                                } else {
                                    seleccionados.remove(templo.id)
                                }
                            }
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(templo.nombre, style = MaterialTheme.typography.bodyLarge)
                            if (marcado) {
                                Text(
                                    text = "Parada N° ${posicion + 1}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            if (seleccionados.isNotEmpty()) {
                val tiempoEstimado = seleccionados.size * 20 + (seleccionados.size - 1).coerceAtLeast(0) * 10
                Text(
                    text = "Tiempo estimado: $tiempoEstimado min (${seleccionados.size} parada(s))",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            Button(
                onClick = {
                    if (titulo.isNotBlank() && seleccionados.isNotEmpty()) {
                        scope.launch {
                            RepositorioDatos.crearRutaRemoto(titulo, descripcion, seleccionados.toList())
                            onRutaCreada()
                        }
                    }
                },
                enabled = titulo.isNotBlank() && seleccionados.isNotEmpty(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Ruta")
            }
        }
    }
}
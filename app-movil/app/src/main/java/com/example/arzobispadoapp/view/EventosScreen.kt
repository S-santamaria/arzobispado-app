package com.example.arzobispadoapp.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.arzobispadoapp.model.Evento
import com.example.arzobispadoapp.model.RolUsuario
import com.example.arzobispadoapp.viewmodel.EventoViewModel

/**
 * Turista/Colegio: solo consultan eventos. Encargado: además puede crear nuevos.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventosScreen(
    rol: RolUsuario,
    viewModel: EventoViewModel,
    onNavigateToPlanificarVisita: (Int) -> Unit = {},
    onBack: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.cargarEventos()
    }

    var mostrarFormulario by remember { mutableStateOf(false) }
    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Eventos Culturales") },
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
            if (rol == RolUsuario.ENCARGADO) {
                Button(
                    onClick = { mostrarFormulario = !mostrarFormulario },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (mostrarFormulario) "Cancelar" else "Crear Nuevo Evento")
                }

                if (mostrarFormulario) {
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = titulo,
                        onValueChange = { titulo = it },
                        label = { Text("Título") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = descripcion,
                        onValueChange = { descripcion = it },
                        label = { Text("Descripción") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = fecha,
                        onValueChange = { fecha = it },
                        label = { Text("Fecha (AAAA-MM-DD)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = {
                            if (titulo.isNotBlank()) {
                                viewModel.agregarEvento(
                                    Evento(titulo = titulo, descripcion = descripcion, fecha = fecha)
                                )
                                titulo = ""
                                descripcion = ""
                                fecha = ""
                                mostrarFormulario = false
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Guardar Evento")
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(viewModel.listaEventos) { evento ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(evento.titulo, style = MaterialTheme.typography.titleMedium)
                            Text(evento.fecha, style = MaterialTheme.typography.bodySmall)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(evento.descripcion, style = MaterialTheme.typography.bodyMedium)
                            if (evento.temploId > 0) {
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedButton(
                                    onClick = { onNavigateToPlanificarVisita(evento.temploId) },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Planificar Visita a este recinto")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

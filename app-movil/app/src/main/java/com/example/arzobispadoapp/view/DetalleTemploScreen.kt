package com.example.arzobispadoapp.view

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.arzobispadoapp.viewmodel.EventoViewModel
import com.example.arzobispadoapp.viewmodel.TemploViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleTemploScreen(
    temploId: Int,
    viewModel: TemploViewModel,
    eventoViewModel: EventoViewModel,
    onNavigateToPlanificarVisita: (Int) -> Unit = {},
    onBack: () -> Unit
) {
    LaunchedEffect(Unit) {
        eventoViewModel.cargarEventos()
    }

    val templo = viewModel.obtenerTemploPorId(temploId)
    val eventosDelTemplo = eventoViewModel.eventosDeTemplo(temploId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle del Templo") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("< Volver")
                    }
                },
                actions = {
                    if (templo != null) {
                        IconButton(onClick = { viewModel.toggleFavorito(templo.id) }) {
                            Icon(
                                imageVector = if (templo.esFavorito) Icons.Filled.Star else Icons.Outlined.StarOutline,
                                contentDescription = "Marcar como favorito",
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        if (templo == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Templo no encontrado.")
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp)
            ) {
                Text(
                    text = templo.nombre,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                AssistChip(
                    onClick = {},
                    label = { Text(templo.estado.name) }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Ubicación:",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = "${templo.direccion}, ${templo.comuna}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = "Lat/Lng: ${templo.latitud}, ${templo.longitud}",
                            style = MaterialTheme.typography.bodySmall
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Horario:",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = "${templo.horarioApertura} - ${templo.horarioCierre}",
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Descripción Patrimonial:",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = templo.descripcion.ifBlank { "Sin descripción registrada." },
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { onNavigateToPlanificarVisita(templo.id) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Planificar Visita")
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Próximos eventos",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(4.dp))

                if (eventosDelTemplo.isEmpty()) {
                    Text(
                        text = "No hay eventos programados.",
                        style = MaterialTheme.typography.bodySmall
                    )
                } else {
                    eventosDelTemplo.forEach { evento ->
                        Text(
                            text = "• ${evento.titulo} (${evento.fecha})",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

package com.example.arzobispadoapp.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.arzobispadoapp.model.EstadoRecinto
import com.example.arzobispadoapp.viewmodel.TemploViewModel

/**
 * Flujo: Encargado -> Mi recinto -> Estado -> EN_CELEBRACION (ejemplo del documento).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiRecintoScreen(
    temploId: Int,
    viewModel: TemploViewModel,
    onBack: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.cargarTemplos()
    }

    val templo = viewModel.obtenerTemploPorId(temploId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Recinto") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("< Volver") }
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
                Text("No tienes un recinto asignado todavía.")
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
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${templo.direccion}, ${templo.comuna}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Horario: ${templo.horarioApertura} - ${templo.horarioCierre}",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Estado actual: ${templo.estado}",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    EstadoRecinto.entries.forEach { estado ->
                        FilterChip(
                            selected = templo.estado == estado,
                            onClick = { viewModel.actualizarEstado(templo.id, estado) },
                            label = { Text(estado.name) }
                        )
                    }
                }
            }
        }
    }
}

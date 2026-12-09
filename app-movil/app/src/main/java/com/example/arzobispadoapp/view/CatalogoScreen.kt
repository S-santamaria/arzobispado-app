package com.example.arzobispadoapp.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.arzobispadoapp.model.Templo
import com.example.arzobispadoapp.viewmodel.TemploViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogoScreen(
    viewModel: TemploViewModel,
    onTemploClick: (Int) -> Unit,
    onEscanearQRClick: () -> Unit,
    onBack: () -> Unit
) {
    // Forzar recarga desde SQLite cada vez que la pantalla pasa a primer plano
    LaunchedEffect(Unit) {
        viewModel.cargarTemplos()
    }

    val templos = viewModel.listaTemplos

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Catálogo de Templos") },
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
            Button(
                onClick = onEscanearQRClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Escanear Código QR")
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(templos) { templo ->
                    TemploItemCard(
                        templo = templo,
                        onClick = { onTemploClick(templo.id) },
                        onDeleteClick = { viewModel.eliminarTemplo(templo.id) },
                        onFavoritoClick = { viewModel.toggleFavorito(templo.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun TemploItemCard(
    templo: Templo,
    onClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onFavoritoClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = templo.nombre,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "${templo.direccion}, ${templo.comuna}",
                    style = MaterialTheme.typography.bodySmall
                )
                Text(
                    text = "Horario: ${templo.horarioApertura} - ${templo.horarioCierre}",
                    style = MaterialTheme.typography.labelSmall
                )
                Spacer(modifier = Modifier.height(4.dp))
                AssistChip(
                    onClick = {},
                    label = { Text(templo.estado.name) }
                )
            }
            Row {
                IconButton(onClick = onFavoritoClick) {
                    Icon(
                        imageVector = if (templo.esFavorito) Icons.Filled.Star else Icons.Outlined.StarOutline,
                        contentDescription = "Marcar como favorito",
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }
                IconButton(onClick = onDeleteClick) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Eliminar templo",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

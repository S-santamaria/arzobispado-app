package com.example.arzobispadoapp.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.arzobispadoapp.data.RepositorioDatos
import com.example.arzobispadoapp.model.RutaCultural

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RutasScreen(
    onNavigateToCrearRuta: () -> Unit = {},
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    var rutas by androidx.compose.runtime.remember {
        androidx.compose.runtime.mutableStateOf(listOf<RutaCultural>())
    }

    LaunchedEffect(Unit) {
        rutas = RepositorioDatos.obtenerRutasRemoto()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Rutas Patrimoniales") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("< Volver")
                    }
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
                onClick = onNavigateToCrearRuta,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("+ Armar Nueva Ruta")
            }

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                item {
                    for (ruta in rutas) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = ruta.titulo,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Duración estimada: ${ruta.duracionHoras} hrs" +
                                            if (ruta.distancia.isNotBlank()) " | Distancia: ${ruta.distancia}" else "",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = ruta.descripcion,
                                    style = MaterialTheme.typography.bodyMedium
                                )

                                if (ruta.listaTemplos.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "Paradas (en orden):",
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    ruta.listaTemplos.forEachIndexed { index, templo ->
                                        Text(
                                            text = "${index + 1}. ${templo.nombre}",
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

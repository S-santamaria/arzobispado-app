package com.example.arzobispadoapp.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.arzobispadoapp.model.EstadoRecinto
import com.example.arzobispadoapp.model.Templo
import com.example.arzobispadoapp.viewmodel.TemploViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroTemploScreen(
    viewModel: TemploViewModel,
    onBack: () -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var comuna by remember { mutableStateOf("") }
    var horarioApertura by remember { mutableStateOf("09:00") }
    var horarioCierre by remember { mutableStateOf("18:00") }
    var descripcion by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registrar Templo") },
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
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del Templo") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = direccion,
                onValueChange = { direccion = it },
                label = { Text("Dirección") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = comuna,
                onValueChange = { comuna = it },
                label = { Text("Comuna") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = horarioApertura,
                onValueChange = { horarioApertura = it },
                label = { Text("Horario de Apertura") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = horarioCierre,
                onValueChange = { horarioCierre = it },
                label = { Text("Horario de Cierre") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción histórica") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = {
                    if (nombre.isNotBlank()) {
                        val nuevoTemplo = Templo(
                            id = 0,
                            nombre = nombre,
                            direccion = direccion,
                            comuna = comuna,
                            horarioApertura = horarioApertura,
                            horarioCierre = horarioCierre,
                            descripcion = descripcion,
                            estado = EstadoRecinto.ABIERTO
                        )
                        viewModel.agregarTemplo(nuevoTemplo)
                        onBack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Templo")
            }
        }
    }
}

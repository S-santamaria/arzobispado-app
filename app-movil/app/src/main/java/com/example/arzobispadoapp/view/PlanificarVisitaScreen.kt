package com.example.arzobispadoapp.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.arzobispadoapp.data.RepositorioDatos
import com.example.arzobispadoapp.model.Visita
import com.example.arzobispadoapp.viewmodel.TemploViewModel
import com.example.arzobispadoapp.viewmodel.VisitaViewModel

/**
 * Flujo del caso: FICHA RECINTO / EVENTO -> PLANIFICAR VISITA -> Fecha Hora
 * Cantidad personas -> ¿Requiere guía? -> Confirmar -> VISITA AGENDADA.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlanificarVisitaScreen(
    temploId: Int,
    temploViewModel: TemploViewModel,
    visitaViewModel: VisitaViewModel,
    onVisitaAgendada: () -> Unit,
    onBack: () -> Unit
) {
    val templo = temploViewModel.obtenerTemploPorId(temploId)

    var fecha by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }
    var cantidadPersonas by remember { mutableStateOf("1") }
    var requiereGuia by remember { mutableStateOf(false) }
    var confirmada by remember { mutableStateOf(false) }
    var guiaAsignado by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Planificar Visita") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("< Volver") }
                }
            )
        }
    ) { innerPadding ->
        if (confirmada) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "VISITA AGENDADA",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${templo?.nombre.orEmpty()} · $fecha $hora · $cantidadPersonas persona(s)",
                    style = MaterialTheme.typography.bodyMedium
                )
                if (requiereGuia) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Guía asignado: $guiaAsignado",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
                Button(onClick = onVisitaAgendada, modifier = Modifier.fillMaxWidth()) {
                    Text("Aceptar")
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp)
            ) {
                Text(
                    text = templo?.nombre ?: "Recinto",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = fecha,
                    onValueChange = { fecha = it },
                    label = { Text("Fecha (AAAA-MM-DD)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = hora,
                    onValueChange = { hora = it },
                    label = { Text("Hora (HH:MM)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = cantidadPersonas,
                    onValueChange = { nuevo -> if (nuevo.all { it.isDigit() }) cantidadPersonas = nuevo },
                    label = { Text("Cantidad de personas") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Checkbox(checked = requiereGuia, onCheckedChange = { requiereGuia = it })
                    Text("¿Requiere guía?")
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        if (fecha.isNotBlank() && hora.isNotBlank() && cantidadPersonas.isNotBlank()) {
                            guiaAsignado = RepositorioDatos.asignarGuiaSiCorresponde(requiereGuia)
                            visitaViewModel.agendarVisita(
                                Visita(
                                    temploId = temploId,
                                    temploNombre = templo?.nombre ?: "",
                                    fecha = fecha,
                                    hora = hora,
                                    cantidadPersonas = cantidadPersonas.toIntOrNull() ?: 1,
                                    requiereGuia = requiereGuia,
                                    guiaAsignado = guiaAsignado
                                )
                            )
                            confirmada = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Confirmar")
                }
            }
        }
    }
}

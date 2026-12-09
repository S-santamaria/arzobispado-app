package com.example.arzobispadoapp.view

import android.Manifest
import android.content.pm.PackageManager
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.compose.rememberLauncherForActivityResult
import com.example.arzobispadoapp.model.Templo
import com.example.arzobispadoapp.viewmodel.TemploViewModel
import com.google.android.gms.location.LocationServices
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

/**
 * "Mapa y GPS": sin una API Key de Google Maps (se provisiona desde la
 * cuenta de Google Cloud del equipo, no desde aquí) se muestra la red de
 * templos ordenada por cercanía real al usuario, usando el GPS del
 * dispositivo (FusedLocationProviderClient) y la fórmula de Haversine.
 * Si el equipo cuenta con una API Key, este mismo listado se puede
 * reemplazar por un GoogleMap() de la librería Maps Compose sin tocar
 * el resto de la navegación.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapaScreen(
    viewModel: TemploViewModel,
    onTemploClick: (Int) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    LaunchedEffect(Unit) { viewModel.cargarTemplos() }

    var permisoConcedido by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) ==
                PackageManager.PERMISSION_GRANTED
        )
    }
    var miLat by remember { mutableStateOf<Double?>(null) }
    var miLng by remember { mutableStateOf<Double?>(null) }

    val lanzadorPermiso = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido -> permisoConcedido = concedido }

    LaunchedEffect(Unit) {
        if (!permisoConcedido) lanzadorPermiso.launch(Manifest.permission.ACCESS_FINE_LOCATION)
    }

    LaunchedEffect(permisoConcedido) {
        if (permisoConcedido) {
            runCatching {
                val cliente = LocationServices.getFusedLocationProviderClient(context)
                cliente.lastLocation.addOnSuccessListener { ubicacion ->
                    if (ubicacion != null) {
                        miLat = ubicacion.latitude
                        miLng = ubicacion.longitude
                    }
                }
            }
        }
    }

    val templos = viewModel.listaTemplos
    val ordenados = if (miLat != null && miLng != null) {
        templos.sortedBy { distanciaKm(miLat!!, miLng!!, it.latitud, it.longitud) }
    } else {
        templos
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mapa de la Red Patrimonial") },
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
            if (!permisoConcedido) {
                Text(
                    text = "Activa el permiso de ubicación para ver los recintos ordenados por cercanía.",
                    style = MaterialTheme.typography.bodyMedium
                )
            } else if (miLat == null) {
                Text(
                    text = "Obteniendo tu ubicación GPS...",
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                Text(
                    text = "Recintos ordenados por cercanía a tu ubicación actual:",
                    style = MaterialTheme.typography.titleSmall
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(ordenados) { templo ->
                    TarjetaTemploMapa(
                        templo = templo,
                        distanciaKm = if (miLat != null && miLng != null) {
                            distanciaKm(miLat!!, miLng!!, templo.latitud, templo.longitud)
                        } else null,
                        onClick = { onTemploClick(templo.id) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@androidx.compose.runtime.Composable
private fun TarjetaTemploMapa(
    templo: Templo,
    distanciaKm: Double?,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(templo.nombre, style = MaterialTheme.typography.titleMedium)
                Text(
                    "Lat/Lng: ${templo.latitud}, ${templo.longitud}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            if (distanciaKm != null) {
                Text(
                    text = "%.1f km".format(distanciaKm),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

/** Fórmula de Haversine: distancia real en km entre dos coordenadas GPS. */
private fun distanciaKm(lat1: Double, lng1: Double, lat2: Double, lng2: Double): Double {
    val radioTierraKm = 6371.0
    val dLat = Math.toRadians(lat2 - lat1)
    val dLng = Math.toRadians(lng2 - lng1)
    val a = sin(dLat / 2) * sin(dLat / 2) +
            cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
            sin(dLng / 2) * sin(dLng / 2)
    val c = 2 * atan2(sqrt(a), sqrt(1 - a))
    return radioTierraKm * c
}

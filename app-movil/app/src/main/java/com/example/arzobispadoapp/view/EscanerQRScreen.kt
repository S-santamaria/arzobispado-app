package com.example.arzobispadoapp.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.arzobispadoapp.ui.LectorQR

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EscanerQRScreen(
    onResultadoQR: (String) -> Unit = {},
    onBack: () -> Unit
) {
    var codigoDetectado by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Escanear Código QR") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("< Volver") }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                LectorQR(
                    onCodigoEscaneado = { codigo ->
                        if (codigoDetectado == null) {
                            codigoDetectado = codigo
                            onResultadoQR(codigo)
                        }
                    }
                )
            }

            codigoDetectado?.let { codigo ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Código escaneado: $codigo",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = onBack) {
                            Text("Aceptar")
                        }
                    }
                }
            }
        }
    }
}
package com.example.arzobispadoapp.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.arzobispadoapp.data.RepositorioDatos
import com.example.arzobispadoapp.model.Visita
import kotlinx.coroutines.launch

class VisitaViewModel(application: Application) : AndroidViewModel(application) {

    val visitas = mutableStateListOf<Visita>()
    val listaVisitas: List<Visita> get() = visitas

    init {
        cargarVisitas()
    }

    fun cargarVisitas() {
        viewModelScope.launch {
            val lista = RepositorioDatos.obtenerVisitasRemoto()
            visitas.clear()
            visitas.addAll(lista)
        }
    }

    fun agendarVisita(visita: Visita) {
        viewModelScope.launch {
            val ok = RepositorioDatos.agendarVisitaRemoto(visita)
            if (ok) cargarVisitas()
        }
    }
}
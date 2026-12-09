package com.example.arzobispadoapp.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.arzobispadoapp.data.RepositorioDatos
import com.example.arzobispadoapp.model.Evento
import kotlinx.coroutines.launch

class EventoViewModel(application: Application) : AndroidViewModel(application) {

    val eventos = mutableStateListOf<Evento>()
    val listaEventos: List<Evento> get() = eventos

    init {
        cargarEventos()
    }

    fun cargarEventos() {
        viewModelScope.launch {
            val lista = RepositorioDatos.obtenerEventosRemoto()
            eventos.clear()
            eventos.addAll(lista)
        }
    }

    fun eventosDeTemplo(temploId: Int): List<Evento> {
        return eventos.filter { it.temploId == temploId }
    }

    fun agregarEvento(evento: Evento) {
        viewModelScope.launch {
            val ok = RepositorioDatos.crearEventoRemoto(evento)
            if (ok) cargarEventos()
        }
    }
}
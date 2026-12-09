package com.example.arzobispadoapp.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.arzobispadoapp.data.RepositorioDatos
import com.example.arzobispadoapp.model.EstadoRecinto
import com.example.arzobispadoapp.model.Templo
import kotlinx.coroutines.launch

class TemploViewModel(application: Application) : AndroidViewModel(application) {

    val templos = mutableStateListOf<Templo>()
    val listaTemplos: List<Templo> get() = templos

    init {
        cargarTemplos()
    }

    fun cargarTemplos() {
        viewModelScope.launch {
            val lista = RepositorioDatos.obtenerTemplosRemoto()
            templos.clear()
            templos.addAll(lista)
        }
    }

    fun obtenerTemploPorId(id: Int): Templo? {
        return templos.find { it.id == id }
    }

    fun agregarTemplo(templo: Templo) {
        viewModelScope.launch {
            val ok = RepositorioDatos.crearTemploRemoto(templo)
            if (ok) cargarTemplos()
        }
    }

    fun actualizarEstado(temploId: Int, nuevoEstado: EstadoRecinto) {
        viewModelScope.launch {
            val ok = RepositorioDatos.actualizarEstadoTemploRemoto(temploId, nuevoEstado)
            if (ok) cargarTemplos()
        }
    }

    fun toggleFavorito(temploId: Int) {
        RepositorioDatos.toggleFavoritoLocal(temploId)
        cargarTemplos()
    }

    fun eliminarTemplo(id: Int) {
        viewModelScope.launch {
            val ok = RepositorioDatos.eliminarTemploRemoto(id)
            if (ok) cargarTemplos()
        }
    }
}

package com.example.arzobispadoapp.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.arzobispadoapp.model.Usuario

class SesionViewModel : ViewModel() {

    var usuarioActual = mutableStateOf<Usuario?>(null)
        private set

    fun iniciarSesion(usuario: Usuario) {
        usuarioActual.value = usuario
    }

    fun cerrarSesion() {
        usuarioActual.value = null
    }
}

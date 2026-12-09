package com.example.arzobispadoapp.model

data class Usuario(
    val id: Int = 0,
    val nombreCompleto: String,
    val correo: String,
    val contrasena: String = "",
    val rol: RolUsuario = RolUsuario.TURISTA,
    // Solo aplica cuando rol == ENCARGADO: qué recinto administra.
    val temploAsignadoId: Int? = null
)

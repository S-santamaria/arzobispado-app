package com.example.arzobispadoapp.model

data class Evento(
    val id: Int = 0,
    val temploId: Int = 0,
    val titulo: String = "",
    val descripcion: String = "",
    val fecha: String = "",
    val tipo: String = "Actividad cultural"
)

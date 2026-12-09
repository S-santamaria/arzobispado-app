package com.example.arzobispadoapp.model

data class RutaCultural(
    val id: Int = 0,
    val titulo: String,
    val descripcion: String,
    val duracionHoras: String,
    val distancia: String = "",
    val listaTemplos: List<Templo> = emptyList()
)

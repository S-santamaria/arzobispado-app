package com.example.arzobispadoapp.model

data class Templo(
    val id: Int = 0,
    val nombre: String = "",
    val direccion: String = "",
    val comuna: String = "",
    val latitud: Double = 0.0,
    val longitud: Double = 0.0,
    val horarioApertura: String = "09:00",
    val horarioCierre: String = "18:00",
    val descripcion: String = "",
    val imagenRes: String = "",
    val estado: EstadoRecinto = EstadoRecinto.ABIERTO,
    val esFavorito: Boolean = false
)

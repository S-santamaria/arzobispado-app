package com.example.arzobispadoapp.model

/**
 * Los 3 perfiles definidos en el caso "Red Patrimonial de Santiago":
 * - TURISTA: explora recintos, horarios, eventos, rutas y favoritos.
 * - COLEGIO: mismo flujo que turista, orientado a visitas grupales/pedagógicas.
 * - ENCARGADO: administra el estado, horarios y eventos de su recinto.
 */
enum class RolUsuario {
    TURISTA,
    COLEGIO,
    ENCARGADO
}

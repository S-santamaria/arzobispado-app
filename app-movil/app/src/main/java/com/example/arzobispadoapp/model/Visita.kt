package com.example.arzobispadoapp.model

/**
 * Flujo: FICHA RECINTO / EVENTO -> PLANIFICAR VISITA -> Fecha/Hora/Cantidad
 * personas -> ¿Requiere guía? -> Confirmar -> VISITA AGENDADA.
 */
data class Visita(
    val id: Int = 0,
    val temploId: Int = 0,
    val temploNombre: String = "",
    val fecha: String = "",
    val hora: String = "",
    val cantidadPersonas: Int = 1,
    val requiereGuia: Boolean = false,
    val guiaAsignado: String = ""
)

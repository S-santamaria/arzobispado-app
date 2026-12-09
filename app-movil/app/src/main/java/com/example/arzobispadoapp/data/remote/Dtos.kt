package com.example.arzobispadoapp.data.remote

// =========================================================
// DTOs que RECIBIMOS desde el backend (lo que llega en las respuestas)
// =========================================================

data class RecintoDto(
    val id: Long,
    val nombre: String,
    val direccion: String,
    val comuna: String?,
    val latitud: Double,
    val longitud: Double,
    val horarioApertura: String?,
    val horarioCierre: String?,
    val descripcionHistorica: String?,
    val imagenUrl: String?,
    val estado: String
)

data class GuiaDto(
    val id: Long,
    val nombreCompleto: String,
    val disponible: Boolean
)

data class UsuarioDto(
    val id: Long,
    val nombreCompleto: String,
    val correo: String,
    val rol: String
)

data class ParadaRutaDto(
    val id: Long,
    val recinto: RecintoDto,
    val orden: Int
)

data class RutaDto(
    val id: Long,
    val titulo: String,
    val descripcion: String?,
    val tiempoEstimadoMinutos: Int?,
    val paradas: List<ParadaRutaDto>
)

data class EventoDto(
    val id: Long,
    val recinto: RecintoDto?,
    val titulo: String,
    val descripcion: String?,
    val fecha: String,
    val tipo: String?
)

data class VisitaDto(
    val id: Long,
    val usuario: UsuarioDto?,
    val recinto: RecintoDto?,
    val ruta: RutaDto?,
    val fecha: String,
    val hora: String,
    val cantidadPersonas: Int,
    val requiereGuia: Boolean,
    val guia: GuiaDto?,
    val estado: String?
)

data class AuthResponseDto(
    val token: String,
    val usuarioId: Long,
    val nombreCompleto: String,
    val rol: String
)

// =========================================================
// DTOs que ENVIAMOS hacia el backend (lo que mandamos en el body)
// =========================================================

data class LoginRequestDto(
    val correo: String,
    val contrasena: String
)

data class RecintoRequestDto(
    val nombre: String,
    val direccion: String,
    val comuna: String,
    val latitud: Double,
    val longitud: Double,
    val horarioApertura: String,
    val horarioCierre: String,
    val descripcionHistorica: String,
    val imagenUrl: String? = null
)

data class CambiarEstadoRequestDto(
    val estado: String
)

data class EventoRequestDto(
    val recintoId: Long,
    val titulo: String,
    val descripcion: String,
    val fecha: String,
    val tipo: String
)

data class VisitaRequestDto(
    val recintoId: Long,
    val rutaId: Long?,
    val fecha: String,
    val hora: String,
    val cantidadPersonas: Int,
    val requiereGuia: Boolean
)

data class RutaRequestDto(
    val titulo: String,
    val descripcion: String,
    val recintoIds: List<Long>
)
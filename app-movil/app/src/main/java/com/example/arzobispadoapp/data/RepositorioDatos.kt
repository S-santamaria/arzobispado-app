package com.example.arzobispadoapp.data

import android.content.Context
import com.example.arzobispadoapp.data.remote.CambiarEstadoRequestDto
import com.example.arzobispadoapp.data.remote.EventoDto
import com.example.arzobispadoapp.data.remote.EventoRequestDto
import com.example.arzobispadoapp.data.remote.LoginRequestDto
import com.example.arzobispadoapp.data.remote.RecintoDto
import com.example.arzobispadoapp.data.remote.RecintoRequestDto
import com.example.arzobispadoapp.data.remote.RetrofitClient
import com.example.arzobispadoapp.data.remote.RutaRequestDto
import com.example.arzobispadoapp.data.remote.SesionManager
import com.example.arzobispadoapp.data.remote.VisitaDto
import com.example.arzobispadoapp.data.remote.VisitaRequestDto
import com.example.arzobispadoapp.model.EstadoRecinto
import com.example.arzobispadoapp.model.Evento
import com.example.arzobispadoapp.model.Guia
import com.example.arzobispadoapp.model.RolUsuario
import com.example.arzobispadoapp.model.RutaCultural
import com.example.arzobispadoapp.model.Templo
import com.example.arzobispadoapp.model.Usuario
import com.example.arzobispadoapp.model.Visita

object RepositorioDatos {

    // Un usuario de prueba por cada uno de los 3 perfiles que exige el caso.
    val usuariosPrueba = listOf(
        Usuario(
            id = 1,
            nombreCompleto = "María Torres",
            correo = "turista@arzobispado.cl",
            contrasena = "123456",
            rol = RolUsuario.TURISTA
        ),
        Usuario(
            id = 2,
            nombreCompleto = "Colegio San Ignacio",
            correo = "colegio@arzobispado.cl",
            contrasena = "123456",
            rol = RolUsuario.COLEGIO
        ),
        Usuario(
            id = 3,
            nombreCompleto = "Juan Pérez",
            correo = "encargado@arzobispado.cl",
            contrasena = "123456",
            rol = RolUsuario.ENCARGADO,
            temploAsignadoId = 1
        )
    )

    fun validarLogin(correo: String, contrasena: String): Usuario? {
        return usuariosPrueba.find {
            it.correo.equals(correo, ignoreCase = true) && it.contrasena == contrasena
        }
    }

    /**
     * Login real contra el backend: manda correo/clave, y si el backend responde
     * bien, guarda el token JWT en SesionManager para que las próximas peticiones
     * vayan autenticadas, y arma un Usuario local con lo que devolvió el backend.
     */
    suspend fun loginRemoto(correo: String, contrasena: String): Usuario? {
        return try {
            val respuesta = RetrofitClient.apiService.login(LoginRequestDto(correo, contrasena))
            if (respuesta.isSuccessful) {
                val body = respuesta.body() ?: return null
                SesionManager.token = body.token
                val rolUsuario = RolUsuario.valueOf(body.rol)
                Usuario(
                    id = body.usuarioId.toInt(),
                    nombreCompleto = body.nombreCompleto,
                    correo = correo,
                    rol = rolUsuario,
                    temploAsignadoId = if (rolUsuario == RolUsuario.ENCARGADO) 1 else null
                )
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }

    // ---------- Favoritos (el backend no guarda esto; se mantiene local, en memoria) ----------
    private val favoritosIds = mutableSetOf<Int>()

    fun toggleFavoritoLocal(temploId: Int) {
        if (favoritosIds.contains(temploId)) favoritosIds.remove(temploId) else favoritosIds.add(temploId)
    }

    private fun RecintoDto.aTemplo(): Templo {
        return Templo(
            id = id.toInt(),
            nombre = nombre,
            direccion = direccion,
            comuna = comuna ?: "",
            latitud = latitud,
            longitud = longitud,
            horarioApertura = horarioApertura ?: "",
            horarioCierre = horarioCierre ?: "",
            descripcion = descripcionHistorica ?: "",
            imagenRes = imagenUrl ?: "",
            estado = runCatching { EstadoRecinto.valueOf(estado) }.getOrDefault(EstadoRecinto.ABIERTO),
            esFavorito = favoritosIds.contains(id.toInt())
        )
    }

    // ---------- Recintos / Templos (contra el backend) ----------

    suspend fun obtenerTemplosRemoto(): List<Templo> {
        return try {
            val respuesta = RetrofitClient.apiService.obtenerRecintos()
            if (respuesta.isSuccessful) respuesta.body()?.map { it.aTemplo() } ?: emptyList() else emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun crearTemploRemoto(templo: Templo): Boolean {
        return try {
            val request = RecintoRequestDto(
                nombre = templo.nombre,
                direccion = templo.direccion,
                comuna = templo.comuna,
                latitud = templo.latitud,
                longitud = templo.longitud,
                horarioApertura = templo.horarioApertura,
                horarioCierre = templo.horarioCierre,
                descripcionHistorica = templo.descripcion,
                imagenUrl = null
            )
            RetrofitClient.apiService.crearRecinto(request).isSuccessful
        } catch (e: Exception) {
            false
        }
    }

    suspend fun actualizarEstadoTemploRemoto(temploId: Int, nuevoEstado: EstadoRecinto): Boolean {
        return try {
            RetrofitClient.apiService
                .cambiarEstadoRecinto(temploId.toLong(), CambiarEstadoRequestDto(nuevoEstado.name))
                .isSuccessful
        } catch (e: Exception) {
            false
        }
    }

    suspend fun eliminarTemploRemoto(temploId: Int): Boolean {
        return try {
            RetrofitClient.apiService.eliminarRecinto(temploId.toLong()).isSuccessful
        } catch (e: Exception) {
            false
        }
    }

    // ---------- Eventos (contra el backend) ----------

    private fun EventoDto.aEvento(): Evento {
        return Evento(
            id = id.toInt(),
            temploId = recinto?.id?.toInt() ?: 0,
            titulo = titulo,
            descripcion = descripcion ?: "",
            fecha = fecha,
            tipo = tipo ?: "Actividad cultural"
        )
    }

    suspend fun obtenerEventosRemoto(): List<Evento> {
        return try {
            val respuesta = RetrofitClient.apiService.obtenerEventos()
            if (respuesta.isSuccessful) respuesta.body()?.map { it.aEvento() } ?: emptyList() else emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun crearEventoRemoto(evento: Evento): Boolean {
        return try {
            val request = EventoRequestDto(
                recintoId = evento.temploId.toLong(),
                titulo = evento.titulo,
                descripcion = evento.descripcion,
                fecha = evento.fecha,
                tipo = evento.tipo
            )
            RetrofitClient.apiService.crearEvento(request).isSuccessful
        } catch (e: Exception) {
            false
        }
    }

    // ---------- Visitas (contra el backend) ----------

    val guiasDisponibles = listOf(
        Guia(id = 1, nombreCompleto = "Pedro Soto", disponible = true),
        Guia(id = 2, nombreCompleto = "Ana Rivas", disponible = true)
    )

    fun asignarGuiaSiCorresponde(requiereGuia: Boolean): String {
        if (!requiereGuia) return ""
        return guiasDisponibles.firstOrNull { it.disponible }?.nombreCompleto ?: "Sin guías disponibles"
    }

    private fun VisitaDto.aVisita(): Visita {
        return Visita(
            id = id.toInt(),
            temploId = recinto?.id?.toInt() ?: 0,
            temploNombre = recinto?.nombre ?: (ruta?.titulo ?: ""),
            fecha = fecha,
            hora = hora,
            cantidadPersonas = cantidadPersonas,
            requiereGuia = requiereGuia,
            guiaAsignado = guia?.nombreCompleto ?: ""
        )
    }

    suspend fun obtenerVisitasRemoto(): List<Visita> {
        return try {
            val respuesta = RetrofitClient.apiService.misVisitas()
            if (respuesta.isSuccessful) respuesta.body()?.map { it.aVisita() } ?: emptyList() else emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun agendarVisitaRemoto(visita: Visita): Boolean {
        return try {
            val request = VisitaRequestDto(
                recintoId = visita.temploId.toLong(),
                rutaId = null,
                fecha = visita.fecha,
                hora = visita.hora,
                cantidadPersonas = visita.cantidadPersonas,
                requiereGuia = visita.requiereGuia
            )
            RetrofitClient.apiService.agendarVisita(request).isSuccessful
        } catch (e: Exception) {
            false
        }
    }

    // ---------- Rutas (contra el backend) ----------

    suspend fun obtenerRutasRemoto(): List<RutaCultural> {
        return try {
            val respuesta = RetrofitClient.apiService.obtenerRutas()
            if (respuesta.isSuccessful) {
                respuesta.body()?.map { rutaDto ->
                    RutaCultural(
                        id = rutaDto.id.toInt(),
                        titulo = rutaDto.titulo,
                        descripcion = rutaDto.descripcion ?: "",
                        duracionHoras = String.format("%.1f", (rutaDto.tiempoEstimadoMinutos ?: 0) / 60.0),
                        distancia = "",
                        listaTemplos = rutaDto.paradas.sortedBy { it.orden }.map { it.recinto.aTemplo() }
                    )
                } ?: emptyList()
            } else emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun crearRutaRemoto(titulo: String, descripcion: String, temploIds: List<Int>): Boolean {
        return try {
            val request = RutaRequestDto(titulo, descripcion, temploIds.map { it.toLong() })
            RetrofitClient.apiService.crearRuta(request).isSuccessful
        } catch (e: Exception) {
            false
        }
    }
}
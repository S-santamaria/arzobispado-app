package com.example.arzobispadoapp.data.remote

import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequestDto): Response<AuthResponseDto>

    @GET("api/recintos")
    suspend fun obtenerRecintos(): Response<List<RecintoDto>>

    @POST("api/recintos")
    suspend fun crearRecinto(@Body request: RecintoRequestDto): Response<RecintoDto>

    @PATCH("api/recintos/{id}/estado")
    suspend fun cambiarEstadoRecinto(
        @Path("id") id: Long,
        @Body request: CambiarEstadoRequestDto
    ): Response<RecintoDto>

    @DELETE("api/recintos/{id}")
    suspend fun eliminarRecinto(@Path("id") id: Long): Response<Unit>

    @GET("api/eventos")
    suspend fun obtenerEventos(@Query("recintoId") recintoId: Long? = null): Response<List<EventoDto>>

    @POST("api/eventos")
    suspend fun crearEvento(@Body request: EventoRequestDto): Response<EventoDto>

    @GET("api/visitas/mias")
    suspend fun misVisitas(): Response<List<VisitaDto>>

    @POST("api/visitas")
    suspend fun agendarVisita(@Body request: VisitaRequestDto): Response<VisitaDto>

    @PATCH("api/visitas/{id}/cancelar")
    suspend fun cancelarVisita(@Path("id") id: Long): Response<VisitaDto>

    @GET("api/rutas")
    suspend fun obtenerRutas(): Response<List<RutaDto>>

    @POST("api/rutas")
    suspend fun crearRuta(@Body request: RutaRequestDto): Response<RutaDto>
}
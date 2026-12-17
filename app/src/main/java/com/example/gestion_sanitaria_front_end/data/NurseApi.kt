package com.example.gestion_sanitaria_front_end.data

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

/** Endpoints del NurseController del back-end (todos cuelgan de /nurse/). */
interface NurseApi {

    /** POST /nurse/login → true si el usuario y la contraseña existen. */
    @POST("login")
    suspend fun login(@Body credenciales: Nurse): Boolean

    /** GET /nurse/index → todos los enfermeros registrados. */
    @GET("index")
    suspend fun listar(): List<Nurse>

    /** GET /nurse/{name} → enfermero con ese nombre completo, o 404 si no existe. */
    @GET("name/{name}")
    suspend fun buscarPorNombre(@Path("name") nombre: String): Response<Nurse>

    /** POST /nurse/create → registra un nuevo enfermero. */
    @POST("create")
    suspend fun registrar(@Body enfermero: Nurse): Response<Nurse>

}

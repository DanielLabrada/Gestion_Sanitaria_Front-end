package com.example.gestion_sanitaria_front_end.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/** Cliente HTTP único para toda la app. */
object RetrofitClient {

    /**
     * Dirección del back-end de Spring Boot (puerto por defecto 8080).
     * - Emulador: 10.0.2.2 es el "localhost" del PC.
     * - Móvil físico: cambiar por la IP del PC en la Wi-Fi (p. ej. 192.168.1.50).
     */
    private const val BASE_URL = "http://10.0.2.2:8080/nurse/"

    val nurseApi: NurseApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NurseApi::class.java)
    }
}

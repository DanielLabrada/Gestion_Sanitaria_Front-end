package com.example.gestion_sanitaria_front_end.data

/**
 * Enfermero tal como lo envía y recibe el back-end (entidad Nurse de Spring Boot).
 * Los nombres de los campos coinciden con las claves del JSON.
 */
data class Nurse(
    val id: Int? = null,
    val fullName: String = "",
    val username: String = "",
    // El back-end nunca la devuelve (WRITE_ONLY): solo se envía en login y registro
    val password: String? = null
)

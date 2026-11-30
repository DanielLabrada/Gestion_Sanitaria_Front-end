package com.example.gestion_sanitaria_front_end.data

import androidx.annotation.StringRes
import com.example.gestion_sanitaria_front_end.R

/** Enfermero de ejemplo. Sus textos son recursos de strings.xml. */
data class Enfermero(
    @param:StringRes val nombre: Int,
    @param:StringRes val especialidad: Int,
    @param:StringRes val icono: Int
)

/** Datos de ejemplo compartidos por las pantallas de listar y buscar. */
val enfermerosEjemplo = listOf(
    Enfermero(R.string.nombre_laura, R.string.especialidad_laura, R.string.icono_enfermera),
    Enfermero(R.string.nombre_carlos, R.string.especialidad_carlos, R.string.icono_enfermero),
    Enfermero(R.string.nombre_ana, R.string.especialidad_ana, R.string.icono_enfermera),
    Enfermero(R.string.nombre_miguel, R.string.especialidad_miguel, R.string.icono_enfermero),
    Enfermero(R.string.nombre_sofia, R.string.especialidad_sofia, R.string.icono_enfermera),
    Enfermero(R.string.nombre_david, R.string.especialidad_david, R.string.icono_enfermero)
)

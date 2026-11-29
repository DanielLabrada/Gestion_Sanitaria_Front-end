package com.example.gestion_sanitaria_front_end.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gestion_sanitaria_front_end.R

data class Enfermero(
    val nombre: String,
    val especialidad: String,
    val icono: String
)

@Composable
fun BusquedaScreen(onVolver: () -> Unit) {

    var nombreBusqueda by rememberSaveable {
        mutableStateOf("")
    }

    var enfermeroSeleccionado by rememberSaveable {
        mutableStateOf("")
    }

    // Datos de ejemplo para mostrar los 3 resultados
    val enfermeros = remember {
        listOf(
            Enfermero(
                nombre = "Laura Martínez",
                especialidad = "Enfermería general",
                icono = "👩‍⚕️"
            ),
            Enfermero(
                nombre = "Carlos García",
                especialidad = "Urgencias",
                icono = "👨‍⚕️"
            ),
            Enfermero(
                nombre = "Ana López",
                especialidad = "Pediatría",
                icono = "👩‍⚕️"
            )
        )
    }

    // Filtrar enfermeros por nombre
    val resultados = enfermeros.filter {
        it.nombre.contains(nombreBusqueda, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.fondo_app))
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "🔍",
            fontSize = 40.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = stringResource(R.string.busqueda_titulo),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.azul_sanitario_oscuro)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = stringResource(R.string.busqueda_subtitulo),
            fontSize = 16.sp,
            color = colorResource(R.color.texto_secundario)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Campo de búsqueda
        OutlinedTextField(
            value = nombreBusqueda,
            onValueChange = {
                nombreBusqueda = it
                enfermeroSeleccionado = ""
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(stringResource(R.string.busqueda_placeholder))
            },
            leadingIcon = {
                Text("🔎")
            },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = colorResource(R.color.azul_sanitario),
                focusedLabelColor = colorResource(R.color.azul_sanitario),
                cursorColor = colorResource(R.color.azul_sanitario)
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(R.string.busqueda_resultados),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.texto_principal),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Resultados
        if (resultados.isEmpty()) {

            Text(
                text = stringResource(R.string.busqueda_sin_resultados),
                color = colorResource(R.color.texto_secundario),
                modifier = Modifier.padding(16.dp)
            )

        } else {

            resultados.forEach { enfermero ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .clickable {
                            enfermeroSeleccionado = enfermero.nombre
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (
                            enfermeroSeleccionado == enfermero.nombre
                        ) {
                            colorResource(R.color.azul_claro)
                        } else {
                            colorResource(R.color.white)
                        }
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 3.dp
                    )
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = enfermero.icono,
                            fontSize = 32.sp
                        )

                        Spacer(modifier = Modifier.size(16.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = enfermero.nombre,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = colorResource(R.color.texto_principal)
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = enfermero.especialidad,
                                fontSize = 14.sp,
                                color = colorResource(R.color.texto_secundario)
                            )
                        }
                    }
                }
            }
        }

        // Información del enfermero seleccionado
        if (enfermeroSeleccionado.isNotEmpty()) {

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${stringResource(R.string.busqueda_seleccionado)}: $enfermeroSeleccionado",
                color = colorResource(R.color.verde_salud),
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onVolver,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.azul_sanitario)
            )
        ) {
            Text(stringResource(R.string.volver))
        }
    }
}
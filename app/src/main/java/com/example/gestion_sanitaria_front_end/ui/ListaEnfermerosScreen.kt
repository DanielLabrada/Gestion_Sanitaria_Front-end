package com.example.gestion_sanitaria_front_end.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gestion_sanitaria_front_end.R

@Composable
fun ListaEnfermerosScreen(onVolver: () -> Unit) {

    var enfermeroSeleccionado by rememberSaveable { mutableStateOf("") }

    val enfermeros = remember {
        listOf(
            Enfermero(nombre = "Laura Martínez", especialidad = "Enfermería general", icono = "👩‍⚕️"),
            Enfermero(nombre = "Carlos García", especialidad = "Urgencias", icono = "👨‍⚕️"),
            Enfermero(nombre = "Ana López", especialidad = "Pediatría", icono = "👩‍⚕️"),
            Enfermero(nombre = "Miguel Torres", especialidad = "Quirófano", icono = "👨‍⚕️"),
            Enfermero(nombre = "Sofía Navarro", especialidad = "Geriatría", icono = "👩‍⚕️"),
            Enfermero(nombre = "David Ruiz", especialidad = "Cuidados intensivos", icono = "👨‍⚕️")
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.fondo_app)),
        contentPadding = PaddingValues(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_logo_sanitario),
                    contentDescription = stringResource(R.string.lista_logo_descripcion),
                    modifier = Modifier.size(72.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = stringResource(R.string.lista_titulo),
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.azul_sanitario_oscuro)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = stringResource(R.string.lista_subtitulo),
                    fontSize = 16.sp,
                    color = colorResource(R.color.texto_secundario),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = stringResource(R.string.lista_total, enfermeros.size),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = colorResource(R.color.verde_salud)
                )
            }
        }

        items(enfermeros, key = { it.nombre }) { enfermero ->
            val seleccionado = enfermeroSeleccionado == enfermero.nombre

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        enfermeroSeleccionado = if (seleccionado) "" else enfermero.nombre
                    },
                colors = CardDefaults.cardColors(
                    containerColor = if (seleccionado) {
                        colorResource(R.color.azul_claro)
                    } else {
                        colorResource(R.color.white)
                    }
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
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

                    Column(modifier = Modifier.weight(1f)) {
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

                    if (seleccionado) {
                        Text(
                            text = "✔",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(R.color.verde_salud)
                        )
                    }
                }
            }
        }

        // Mensaje con el enfermero seleccionado
        if (enfermeroSeleccionado.isNotEmpty()) {
            item {
                Text(
                    text = stringResource(R.string.lista_seleccionado, enfermeroSeleccionado),
                    color = colorResource(R.color.verde_salud),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        }

        item {
            Button(
                onClick = onVolver,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.azul_sanitario),
                    contentColor = colorResource(R.color.white)
                )
            ) {
                Text(stringResource(R.string.volver))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ListaEnfermerosScreenPreview() {
    ListaEnfermerosScreen(onVolver = {})
}
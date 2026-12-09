package com.example.gestion_sanitaria_front_end.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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
import com.example.gestion_sanitaria_front_end.data.Nurse

/** Lista de todos los enfermeros registrados (GET /nurse/index). */
@Composable
fun ListaEnfermerosScreen(
    enfermeros: List<Nurse>,
    cargando: Boolean,
    error: Boolean,
    onReintentar: () -> Unit,
    onVolver: () -> Unit
) {
    var idSeleccionado by rememberSaveable { mutableStateOf<Int?>(null) }
    val seleccionado = enfermeros.firstOrNull { it.id == idSeleccionado }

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

                if (!cargando && !error) {
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = stringResource(R.string.lista_total, enfermeros.size),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = colorResource(R.color.verde_salud)
                    )
                }
            }
        }

        when {
            cargando -> item { CircularProgressIndicator(color = colorResource(R.color.azul_sanitario)) }

            error -> item { MensajeErrorConexion(onReintentar = onReintentar) }

            enfermeros.isEmpty() -> item {
                Text(
                    text = stringResource(R.string.lista_vacia),
                    color = colorResource(R.color.texto_secundario)
                )
            }

            else -> items(enfermeros, key = { it.id ?: it.username }) { enfermero ->
                val esSeleccionado = enfermero.id == idSeleccionado
                TarjetaEnfermero(
                    enfermero = enfermero,
                    seleccionado = esSeleccionado,
                    onClick = { idSeleccionado = if (esSeleccionado) null else enfermero.id }
                )
            }
        }

        // Mensaje con el enfermero seleccionado
        if (seleccionado != null) {
            item {
                Text(
                    text = stringResource(R.string.lista_seleccionado, seleccionado.fullName),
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
    ListaEnfermerosScreen(
        enfermeros = listOf(
            Nurse(id = 1, fullName = "María García López", username = "mgarcia"),
            Nurse(id = 2, fullName = "Carlos Ruiz", username = "cruiz")
        ),
        cargando = false,
        error = false,
        onReintentar = {},
        onVolver = {}
    )
}

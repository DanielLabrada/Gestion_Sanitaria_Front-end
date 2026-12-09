package com.example.gestion_sanitaria_front_end.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gestion_sanitaria_front_end.R
import com.example.gestion_sanitaria_front_end.data.Nurse

/** Búsqueda de un enfermero por su nombre completo (GET /nurse/{name}). */
@Composable
fun BusquedaScreen(
    estado: EstadoBusqueda?,
    onBuscar: (nombre: String) -> Unit,
    onVolver: () -> Unit
) {
    var nombreBusqueda by rememberSaveable { mutableStateOf("") }
    var seleccionado by rememberSaveable { mutableStateOf(false) }

    val buscar = {
        seleccionado = false
        onBuscar(nombreBusqueda)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.fondo_app))
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(R.drawable.ic_logo_sanitario),
            contentDescription = stringResource(R.string.busqueda_logo_descripcion),
            modifier = Modifier.size(100.dp)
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
            onValueChange = { nombreBusqueda = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.busqueda_placeholder)) },
            leadingIcon = { Text(stringResource(R.string.busqueda_icono)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { buscar() }),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = colorResource(R.color.white),
                unfocusedContainerColor = colorResource(R.color.white),
                focusedTextColor = colorResource(R.color.texto_principal),
                unfocusedTextColor = colorResource(R.color.texto_principal),
                unfocusedBorderColor = colorResource(R.color.texto_secundario),
                unfocusedLabelColor = colorResource(R.color.texto_secundario),
                focusedBorderColor = colorResource(R.color.azul_sanitario),
                focusedLabelColor = colorResource(R.color.azul_sanitario),
                cursorColor = colorResource(R.color.azul_sanitario)
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = buscar,
            enabled = estado != EstadoBusqueda.Cargando,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.azul_sanitario),
                contentColor = colorResource(R.color.white)
            )
        ) {
            Text(stringResource(R.string.busqueda_boton))
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(R.string.busqueda_resultados),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.texto_principal),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Resultado según el estado de la búsqueda
        when (estado) {
            null -> Text(
                text = stringResource(R.string.busqueda_ayuda),
                color = colorResource(R.color.texto_secundario)
            )

            EstadoBusqueda.Cargando ->
                CircularProgressIndicator(color = colorResource(R.color.azul_sanitario))

            EstadoBusqueda.NoEncontrado -> Text(
                text = stringResource(R.string.busqueda_sin_resultados),
                color = colorResource(R.color.texto_secundario),
                modifier = Modifier.padding(16.dp)
            )

            EstadoBusqueda.Error -> MensajeErrorConexion(onReintentar = null)

            is EstadoBusqueda.Encontrado -> {
                TarjetaEnfermero(
                    enfermero = estado.enfermero,
                    seleccionado = seleccionado,
                    onClick = { seleccionado = !seleccionado }
                )

                if (seleccionado) {
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = stringResource(R.string.busqueda_seleccionado, estado.enfermero.fullName),
                        color = colorResource(R.color.verde_salud),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedButton(onClick = onVolver, modifier = Modifier.fillMaxWidth()) {
            Text(
                text = stringResource(R.string.volver),
                color = colorResource(R.color.azul_sanitario)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BusquedaScreenPreview() {
    BusquedaScreen(
        estado = EstadoBusqueda.Encontrado(
            Nurse(id = 1, fullName = "María García López", username = "mgarcia")
        ),
        onBuscar = {},
        onVolver = {}
    )
}

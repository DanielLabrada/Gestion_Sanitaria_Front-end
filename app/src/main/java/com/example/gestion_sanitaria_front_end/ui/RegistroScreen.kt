package com.example.gestion_sanitaria_front_end.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gestion_sanitaria_front_end.R
import com.example.gestion_sanitaria_front_end.data.Nurse

@Composable
fun RegistroScreen(
    estado: EstadoRegistro?,
    onRegistrar: (Nurse) -> Unit,
    onCambioCampos: () -> Unit,
    onVolver: () -> Unit,
    modifier: Modifier = Modifier
) {
    var nombre by rememberSaveable { mutableStateOf("") }
    var usuario by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    val coloresCampo = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = colorResource(R.color.azul_sanitario),
        focusedLabelColor = colorResource(R.color.azul_sanitario),
        cursorColor = colorResource(R.color.azul_sanitario),
        unfocusedBorderColor = colorResource(R.color.texto_secundario),
        unfocusedLabelColor = colorResource(R.color.texto_secundario),
        focusedTextColor = colorResource(R.color.texto_principal),
        unfocusedTextColor = colorResource(R.color.texto_principal)
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorResource(R.color.fondo_app))
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Registro de enfermero",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.azul_sanitario_oscuro)
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = "Introduce tus datos para crear una cuenta",
            fontSize = 16.sp,
            color = colorResource(R.color.texto_secundario),
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(32.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = {
                nombre = it
                onCambioCampos()
            },
            label = { Text("Nombre completo") },
            singleLine = true,
            colors = coloresCampo,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = usuario,
            onValueChange = {
                usuario = it
                onCambioCampos()
            },
            label = { Text("Usuario") },
            singleLine = true,
            colors = coloresCampo,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                onCambioCampos()
            },
            label = { Text("Contraseña") },
            singleLine = true,
            colors = coloresCampo,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                onRegistrar(
                    Nurse(
                        fullName = nombre,
                        username = usuario,
                        password = password
                    )
                )
            },
            enabled = estado != EstadoRegistro.Cargando,
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.azul_sanitario),
                contentColor = colorResource(R.color.white)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrarse")
        }

        Spacer(Modifier.height(16.dp))

        when (estado) {
            EstadoRegistro.Cargando ->
                CircularProgressIndicator(
                    color = colorResource(R.color.azul_sanitario)
                )

            EstadoRegistro.Registrado ->
                Text(
                    text = "¡Cuenta registrada correctamente!",
                    color = colorResource(R.color.verde_salud),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

            EstadoRegistro.DatosInvalidos ->
                Text(
                    text = "Comprueba los datos. El usuario puede estar ya registrado.",
                    color = colorResource(R.color.rojo_cruz),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

            EstadoRegistro.Error ->
                Text(
                    text = "Error de conexión. No se pudo completar el registro.",
                    color = colorResource(R.color.rojo_cruz),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

            null -> {}
        }

        Spacer(Modifier.height(16.dp))

        OutlinedButton(
            onClick = onVolver,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Volver",
                color = colorResource(R.color.azul_sanitario)
            )
        }
    }
}

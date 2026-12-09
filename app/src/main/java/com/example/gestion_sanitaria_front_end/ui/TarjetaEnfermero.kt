package com.example.gestion_sanitaria_front_end.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gestion_sanitaria_front_end.R
import com.example.gestion_sanitaria_front_end.data.Nurse

/** Tarjeta con los datos de un enfermero, usada en la lista y en la búsqueda. */
@Composable
fun TarjetaEnfermero(
    enfermero: Nurse,
    seleccionado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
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
            Text(text = stringResource(R.string.icono_enfermero), fontSize = 32.sp)

            Spacer(modifier = Modifier.size(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = enfermero.fullName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = colorResource(R.color.texto_principal)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = stringResource(R.string.tarjeta_usuario, enfermero.username),
                    fontSize = 14.sp,
                    color = colorResource(R.color.texto_secundario)
                )
            }

            if (seleccionado) {
                Text(
                    text = stringResource(R.string.lista_marca_seleccion),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.verde_salud)
                )
            }
        }
    }
}

/** Mensaje de error reutilizados por las pantallas conectadas al back-end. */
@Composable
fun MensajeErrorConexion(onReintentar: (() -> Unit)?, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = stringResource(R.string.error_conexion),
            color = colorResource(R.color.rojo_cruz),
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        if (onReintentar != null) {
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(onClick = onReintentar) {
                Text(
                    text = stringResource(R.string.reintentar),
                    color = colorResource(R.color.azul_sanitario)
                )
            }
        }
    }
}

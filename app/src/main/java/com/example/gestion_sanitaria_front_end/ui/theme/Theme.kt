package com.example.gestion_sanitaria_front_end.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import com.example.gestion_sanitaria_front_end.R

/** Tema claro único, con los colores de values/colors.xml. */
@Composable
fun Gestion_Sanitaria_FrontendTheme(content: @Composable () -> Unit) {
    val blanco = colorResource(R.color.white)
    val azul = colorResource(R.color.azul_sanitario)
    val azulOscuro = colorResource(R.color.azul_sanitario_oscuro)
    val azulClaro = colorResource(R.color.azul_claro)
    val verde = colorResource(R.color.verde_salud)
    val fondo = colorResource(R.color.fondo_app)
    val texto = colorResource(R.color.texto_principal)
    val textoSecundario = colorResource(R.color.texto_secundario)

    val colorScheme = lightColorScheme(
        primary = azul,
        onPrimary = blanco,
        primaryContainer = azulClaro,
        onPrimaryContainer = azulOscuro,
        secondary = verde,
        onSecondary = blanco,
        secondaryContainer = azulClaro,
        onSecondaryContainer = azulOscuro,
        tertiary = azulOscuro,
        onTertiary = blanco,
        tertiaryContainer = azulClaro,
        onTertiaryContainer = azulOscuro,
        background = fondo,
        onBackground = texto,
        surface = fondo,
        onSurface = texto,
        surfaceVariant = azulClaro,
        onSurfaceVariant = textoSecundario,
        surfaceTint = azul,
        surfaceContainerLowest = blanco,
        surfaceContainerLow = blanco,
        surfaceContainer = azulClaro,
        surfaceContainerHigh = azulClaro,
        surfaceContainerHighest = azulClaro,
        outline = textoSecundario,
        outlineVariant = textoSecundario,
        error = colorResource(R.color.rojo_cruz),
        onError = blanco
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

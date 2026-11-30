package com.example.gestion_sanitaria_front_end

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import com.example.gestion_sanitaria_front_end.ui.Navegacion
import com.example.gestion_sanitaria_front_end.ui.theme.Gestion_Sanitaria_FrontendTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // El tema es siempre claro: iconos oscuros en las barras del sistema
        val transparente = ContextCompat.getColor(this, android.R.color.transparent)
        val negro = ContextCompat.getColor(this, R.color.black)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(transparente, negro),
            navigationBarStyle = SystemBarStyle.light(transparente, negro)
        )
        setContent {
            Gestion_Sanitaria_FrontendTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Navegacion(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

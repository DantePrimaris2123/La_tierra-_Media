package com.example.deteccionplagas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Sincronizado correctamente como String para coordinar con MenuNavegacionInferior
            var pantallaActual by remember { mutableStateOf("escaneo") }

            if (pantallaActual == "escaneo") {
                // Pantalla de inicio fuera del Scaffold principal
                EscaneoScreen(onBotonPresionado = { pantallaActual = "diagnostico" })
            } else {
                Scaffold(
                    bottomBar = {
                        MenuNavegacionInferior(
                            pestanaSeleccionada = pantallaActual,
                            onPestanaCambiada = { nuevaPestana -> pantallaActual = nuevaPestana }
                        )
                    }
                ) { paddingInterno ->
                    Box(modifier = Modifier.fillMaxSize().padding(paddingInterno)) {
                        when (pantallaActual) {
                            "diagnostico" -> DiagnosticoScreen(
                                onBotonSiguiente = { pantallaActual = "accion" },
                                onBotonAtras = { pantallaActual = "escaneo" }
                            )
                            "accion" -> AccionScreen(
                                onBotonAtras = { pantallaActual = "diagnostico" }
                            )
                            "historial" -> {
                                val datosEjemplo = listOf(
                                    RegistroHistorial("25/06/2026", "Planta Tomate", "Pulgón Detectado")
                                )
                                HistorialScreen(lista = datosEjemplo)
                            }
                            "reportes" -> ReportesScreen()

                            // Soporte añadido para que no quede la pantalla vacía al presionar Ajustes
                            "ajustes" -> {
                                Box(
                                    modifier = Modifier.fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = "Pantalla de Ajustes", fontSize = 18.sp, color = Color.Gray)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
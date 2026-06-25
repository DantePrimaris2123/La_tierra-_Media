package com.example.deteccionplagas

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MenuNavegacionInferior(
    pestanaSeleccionada: String,
    onPestanaCambiada: (String) -> Unit
) {
    // Un Row acomoda los iconos uno al lado del otro horizontalmente como en tu diseño
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(75.dp)
            .background(Color(0xFFF5F5F5)), // Color gris claro idéntico a los teléfonos reales
        horizontalArrangement = Arrangement.SpaceAround, // Divide el espacio en partes iguales para los 4 botones
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Botón 1: Diagnóstico (Se activa si estamos viendo el diagnóstico o la solución)
        BotonItemMenu(
            icono = "🌿",
            texto = "Diagnóstico",
            activo = pestanaSeleccionada == "diagnostico" || pestanaSeleccionada == "accion",
            onClick = { onPestanaCambiada("diagnostico") }
        )
        // Botón 2: Historial
        BotonItemMenu(
            icono = "📖",
            texto = "Historial",
            activo = pestanaSeleccionada == "historial",
            onClick = { onPestanaCambiada("historial") }
        )
        // Botón 3: Reportes
        BotonItemMenu(
            icono = "📊",
            texto = "Reportes",
            activo = pestanaSeleccionada == "reportes",
            onClick = { onPestanaCambiada("reportes") }
        )
        // Botón 4: Ajustes
        BotonItemMenu(
            icono = "⚙️",
            texto = "Ajustes",
            activo = pestanaSeleccionada == "ajustes",
            onClick = { onPestanaCambiada("ajustes") }
        )
    }
}

// Este bloque es el molde reutilizable para fabricar cada uno de los 4 botones del menú
@Composable
fun BotonItemMenu(icono: String, texto: String, activo: Boolean, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .clickable { onClick() } // ¡Elemento Interactivo! Al tocarlo cambia de pantalla
            .padding(6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = icono, fontSize = 20.sp)
        Text(
            text = texto,
            fontSize = 11.sp,
            // Si el botón está seleccionado por el usuario se pinta verde, si no, se queda gris
            color = if (activo) Color(0xFF1B5E20) else Color.Gray,
            fontWeight = if (activo) FontWeight.Bold else FontWeight.Normal
        )
    }
}
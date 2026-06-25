package com.example.deteccionplagas

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AccionScreen(onBotonAtras: () -> Unit) {
    val contexto = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // --- SECCIÓN SUPERIOR: TÍTULO ---
        Column(
            modifier = Modifier.padding(top = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Tratamiento Recomendado",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Sigue las siguientes instrucciones para eliminar la plaga detectada.",
                color = Color.Gray,
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )
        }

        // --- SECCIÓN CENTRAL: CONTENIDO DE PASOS ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1E1E1E), RoundedCornerShape(12.dp))
                .padding(16.dp)
        ) {
            Text(text = "🌱 Paso 1: Aislar la planta afectada.", color = Color.White, fontSize = 15.sp, modifier = Modifier.padding(bottom = 8.dp))
            Text(text = "💦 Paso 2: Aplicar insecticida orgánico por la tarde.", color = Color.White, fontSize = 15.sp, modifier = Modifier.padding(bottom = 8.dp))
            Text(text = "✂️ Paso 3: Podar las hojas muertas o muy comprometidas.", color = Color.White, fontSize = 15.sp)
        }

        // --- SECCIÓN INFERIOR: ACCIONES (BOTONES) ---
        Column(
            modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Botón para simular el guardado de datos usando un Toast interactivo
            Button(
                onClick = {
                    Toast.makeText(contexto, "Tratamiento registrado con éxito", Toast.LENGTH_SHORT).show()
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
                shape = RoundedCornerShape(25.dp),
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text(text = "Sí, Guardar", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            // Botón interactivo para regresar
            Button(
                onClick = onBotonAtras,
                colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
                shape = RoundedCornerShape(25.dp),
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text(text = "Volver al Diagnóstico", color = Color.White, fontSize = 16.sp)
            }
        }
    }
}
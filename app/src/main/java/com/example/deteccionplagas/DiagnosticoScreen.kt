package com.example.deteccionplagas

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DiagnosticoScreen(onBotonSiguiente: () -> Unit, onBotonAtras: () -> Unit) {
    val contexto = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- ENCABEZADO SUPERIOR ---
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 45.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "＜",
                color = Color.Black,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onBotonAtras() } // Acción interactiva: regresa a la cámara
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(text = "DIAGNÓSTICO", color = Color.Black, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.weight(1.2f))
        }

        Spacer(modifier = Modifier.height(25.dp))

        // --- CÍRCULO VERDE DEL ESTETOSCOPIO ---
        Box(
            modifier = Modifier
                .size(70.dp)
                .background(Color(0xFF1B5E20), CircleShape)
                .clickable {
                    // Acción interactiva: Muestra información extra al tocar el estetoscopio
                    Toast.makeText(contexto, "Escaneado con IA médica vegetal", Toast.LENGTH_SHORT).show()
                },
            contentAlignment = Alignment.Center
        ) {
            Text(text = "🩺", color = Color.White, fontSize = 32.sp)
        }

        Spacer(modifier = Modifier.height(30.dp))

        // --- DETALLE DE TEXTOS DE LA ENFERMEDAD ---
        Text(text = "PLAGA:", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.Black, modifier = Modifier.fillMaxWidth())
        Text(text = "MANCHA\nPÚRPURA", fontSize = 42.sp, fontWeight = FontWeight.Black, color = Color.Black, lineHeight = 44.sp, modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(35.dp))

        // --- BOTÓN ROJO DE SEVERIDAD CRÍTICA ---
        Button(
            onClick = onBotonSiguiente, // Acción interactiva: nos salta a la tercera pantalla (Acción)
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth().height(125.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "SEVERIDAD:", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(text = "CRÍTICA", color = Color.White, fontSize = 38.sp, fontWeight = FontWeight.Black)
            }
        }
    }
}
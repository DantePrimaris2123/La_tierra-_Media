package com.example.deteccionplagas

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun EscaneoScreen(onBotonPresionado: () -> Unit) {
    val contexto = LocalContext.current
    var flashActivo by remember { mutableStateOf(false) }
    var multiplicadorZoom by remember { mutableStateOf("1x") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1E2B20))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 45.dp, start = 20.dp, end = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "✕",
                color = Color.White,
                fontSize = 24.sp,
                modifier = Modifier.clickable {
                    Toast.makeText(contexto, "Cerrando escáner...", Toast.LENGTH_SHORT).show()
                }
            )
            Text(text = "ESCANEO", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(
                text = if (flashActivo) "🟡" else "⚡",
                color = Color.White,
                fontSize = 24.sp,
                modifier = Modifier.clickable {
                    flashActivo = !flashActivo
                }
            )
        }

        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .background(Color.Red, RoundedCornerShape(2.dp))
                    .padding(horizontal = 10.dp, vertical = 3.dp)
            ) {
                Text(text = "PLAGA DETECTADA", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Box(modifier = Modifier.size(220.dp).border(3.dp, Color.Red, RoundedCornerShape(4.dp)))
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 135.dp)
                .size(42.dp)
                .background(Color.Black.copy(alpha = 0.6f), CircleShape)
                .clickable {
                    multiplicadorZoom = if (multiplicadorZoom == "1x") "2x" else "1x"
                },
            contentAlignment = Alignment.Center
        ) {
            Text(text = multiplicadorZoom, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }

        Button(
            onClick = { onBotonPresionado() },
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 45.dp)
                .fillMaxWidth(0.75f)
                .height(60.dp)
        ) {
            Text(text = "ANALIZAR", color = Color.Black, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}
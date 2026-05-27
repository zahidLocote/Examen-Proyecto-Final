package com.example.proyectofinal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectofinal.history.HistoryRepository
import com.example.proyectofinal.ui.theme.ProyectoFinalTheme

private val ScoresFont = FontFamily(Font(R.font.brisket))

class ScoresActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProyectoFinalTheme {
                ScoresScreen()
            }
        }
    }
}

@Composable
fun ScoresScreen() {
    val entries by HistoryRepository.entries.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F1E26))
            .padding(16.dp)
    ) {
        Text(
            text = "HISTORIAL",
            color = Color(0xFFF8F1D7),
            fontFamily = ScoresFont,
            fontSize = 34.sp,
            fontWeight = FontWeight.Normal
        )
        if (entries.isEmpty()) {
            Text(
                text = "No hay partidas registradas",
                color = Color(0xFFE8B923),
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        // muestra las partidas de la mas reciente a la mas antigua.
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(top = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(entries) { entry ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF243B4A))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "GANADOR: ${entry.winnerName}",
                            color = Color(0xFF7CFF9B),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "PERDIÓ: ${entry.loserName}",
                            color = Color(0xFFFF8A8A),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Fecha y hora: ${entry.timestamp}",
                            color = Color.White,
                            fontSize = 15.sp
                        )
                        Text(
                            text = "Cartas ganadoras: ${entry.winningHand}",
                            color = Color(0xFFF8F1D7),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

package com.example.proyectofinal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectofinal.ui.theme.ProyectoFinalTheme

private val RulesFont = FontFamily(Font(R.font.brisket))

class RulesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProyectoFinalTheme {
                RulesScreen()
            }
        }
    }
}

@Composable
fun RulesScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F1E26))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "REGLAS",
            color = Color(0xFFF8F1D7),
            fontFamily = RulesFont,
            fontSize = 34.sp,
            fontWeight = FontWeight.Normal
        )
        Text(
            text = "Blackjack:\n" +
                    "- El juego consiste en obtener cartas que en su valor numerico sumen 21 (o establecido) sin pararse.\n" +
                    "- Al inicio del juego se repartiran 2 cartas a cada jugador (1 visible y 1 oculta).\n" +
                    "- Las cartas numericas otorgaran su valor respectivo en puntos, las cartas J Q K tendran un valor de 10 y las cartas de AS pueden valer 1 u 11 segun el jugador.\n" +
                    "Jugador:\n" +
                    "- En cada turno los jugadores pueden decidir si toman una carta nueva o se plantan con su mazo actual.\n" +
                    "- Todo jugador que se pase de 21 pierde automaticamente.\n" +
                    "- Si ambos jugadores no el valor meta (21), gana el jugador con el valor mas cercano.\n" +
                    "Crupier:\n" +
                    "- El crupier o banca se encarga de repartir las cartas.\n" +
                    "- Las cartas del crupier estaran ocultas hasta que todos los jugadores se planten y muestren sus mazos.",

            color = Color.White,
            fontSize = 16.sp,
            modifier = Modifier.padding(top = 12.dp)
        )
    }
}

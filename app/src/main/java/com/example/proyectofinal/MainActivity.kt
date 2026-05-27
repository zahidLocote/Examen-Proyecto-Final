package com.example.proyectofinal

import android.os.Bundle
import android.content.Intent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectofinal.ui.theme.ProyectoFinalTheme

private val BlackjackFont = FontFamily(Font(R.font.brisket))

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProyectoFinalTheme {
                MenuPrincipal()
            }
        }
    }
}

@Composable
fun MenuPrincipal() {
    val scrollState = rememberScrollState()
    val backgroundTop = Color(0xFF132A35)
    val buttonsPanel = Color(0xFF243B4A)
    val context = androidx.compose.ui.platform.LocalContext.current

    Column(modifier = Modifier.fillMaxSize().background(backgroundTop).verticalScroll(scrollState).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "BLACKJACK!",
            color = Color(0xFFF8F1D7),
            fontSize = 50.sp,
            fontFamily = BlackjackFont,
            fontWeight = FontWeight.Normal,
            letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = backgroundTop)
        ) {
            Image(painter = painterResource(id = R.drawable.formas), contentDescription = "Formas de la baraja", modifier = Modifier.fillMaxWidth().padding(16.dp).height(260.dp))
        }

        Spacer(modifier = Modifier.height(28.dp))

        Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), color = buttonsPanel, tonalElevation = 4.dp
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Button(
                    onClick = {
                        //abre la mesa de blackjack
                        context.startActivity(Intent(context, GameActivity::class.java))
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(84.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE8B923)),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    MainButtons(
                        iconRes = R.drawable.naipelogo,
                        text = "Jugar",
                        textColor = Color.Black
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                ElevatedButton(onClick = {
                    // abre el historial de partidas guardadas.
                    context.startActivity(Intent(context, ScoresActivity::class.java))
                },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(78.dp),
                    colors = ButtonDefaults.elevatedButtonColors(containerColor = Color(0xFF3B5566)),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    MainButtons(
                        iconRes = R.drawable.historial,
                        text = "Scores",
                        textColor = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                ElevatedButton(onClick = {
                    // abre las reglas del juego.
                    context.startActivity(Intent(context, RulesActivity::class.java))
                },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(78.dp),
                    colors = ButtonDefaults.elevatedButtonColors(containerColor = Color(0xFF3B5566)),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    MainButtons(
                        iconRes = R.drawable.reglas,
                        text = "Reglas",
                        textColor = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                ElevatedButton(onClick = { },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(78.dp),
                    colors = ButtonDefaults.elevatedButtonColors(containerColor = Color(0xFF3B5566)),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    MainButtons(
                        iconRes = R.drawable.ajustes,
                        text = "Ajustes",
                        textColor = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun MainButtons(iconRes: Int, text: String, textColor: Color) {
    androidx.compose.foundation.layout.Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Box(modifier = Modifier.size(64.dp), contentAlignment = Alignment.Center) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = text,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = text,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProyectoFinalTheme {
        MenuPrincipal()
    }
}

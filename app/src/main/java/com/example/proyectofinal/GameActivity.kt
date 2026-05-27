package com.example.proyectofinal

import android.media.MediaPlayer
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import com.example.proyectofinal.game.BlackjackViewModel
import com.example.proyectofinal.game.PlayingCard
import com.example.proyectofinal.ui.theme.ProyectoFinalTheme
import kotlinx.coroutines.delay

private val BlackjackFont = FontFamily(Font(R.font.brisket))

class GameActivity : ComponentActivity() {
    private val viewModel: BlackjackViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProyectoFinalTheme {
                GameScreen(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun GameScreen(viewModel: BlackjackViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    var showMotivationOverlay by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        // inicia una ronda la primera vez.
        if (uiState.playerHand.isEmpty()) {
            viewModel.startGame()
        }
    }

    LaunchedEffect(uiState.showMotivation) {
        // salta la imagen y el sonido cuando el crupier gana
        if (uiState.showMotivation) {
            showMotivationOverlay = true
            MediaPlayer.create(context, R.raw.fahh).start()
            delay(2000)
            showMotivationOverlay = false
        }
    }
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF0F1E26))
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    text = "BLACKJACK",
                    color = Color(0xFFF8F1D7),
                    fontSize = 34.sp,
                    fontFamily = BlackjackFont,
                    fontWeight = FontWeight.Normal
                )
                Text(
                    text = "Mazo: ${uiState.cardsRemaining}",
                    color = Color(0xFFE8B923),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = uiState.message,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(18.dp))
            HandSection(
                label = "Crupier: ${if (uiState.dealerRevealed) uiState.dealerScore else "?"}",
                cards = uiState.dealerHand,
                hiddenCards = !uiState.dealerRevealed
            )
            Spacer(modifier = Modifier.height(18.dp))
            HandSection(
                label = "Jugador: ${uiState.playerScore}",
                cards = uiState.playerHand,
                hiddenCards = false
            )
            Spacer(modifier = Modifier.height(18.dp))
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = Color(0xFF243B4A)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Button(
                        onClick = { viewModel.continueRound() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE8B923)),
                        shape = RoundedCornerShape(18.dp),
                        enabled = uiState.gameOver
                    ) {
                        Text("Continuar", color = Color.Black, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
                    ) {
                        Button(
                            onClick = { viewModel.hitPlayer() },
                            modifier = Modifier
                                .width(140.dp)
                                .height(56.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3B5566)),
                            shape = RoundedCornerShape(18.dp),
                            enabled = !uiState.gameOver && !uiState.playerStand && uiState.playerHand.isNotEmpty()
                        ) {
                            Text("Pedir", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Button(
                            onClick = { viewModel.stand() },
                            modifier = Modifier
                                .width(140.dp)
                                .height(56.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3B5566)),
                            shape = RoundedCornerShape(18.dp),
                            enabled = !uiState.gameOver && !uiState.playerStand && uiState.playerHand.isNotEmpty()
                        ) {
                            Text("Plantarse", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = { viewModel.resetGame() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7A2E2E)),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Text("Reiniciar", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        if (showMotivationOverlay) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xAA000000)),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier.size(width = 400.dp, height = 300.dp),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.motivacion),
                        contentDescription = "Motivación",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
    }
}

@Composable
private fun HandSection(label: String, cards: List<PlayingCard>, hiddenCards: Boolean) {
    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            color = Color(0xFFF8F1D7),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // La primera carta del crupier se muestra oculta hasta que termina la ronda.
            cards.forEachIndexed { index, card ->
                Card(
                    modifier = Modifier.size(width = 112.dp, height = 160.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Image(
                        painter = painterResource(
                            id = if (hiddenCards && index > 0) R.drawable.partetrasera else card.drawableRes
                        ),
                        contentDescription = if (hiddenCards && index > 0) "Carta oculta" else "${card.rank.displayName} de ${card.suit.displayName}",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
    }
}

package com.example.proyectofinal.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectofinal.history.HistoryRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class BlackjackViewModel : ViewModel() {
    // estado que se usa para reaccionar a cada jugada la interfaz
    private val _uiState = MutableStateFlow(BlackjackUiState())
    val uiState: StateFlow<BlackjackUiState> = _uiState.asStateFlow()

    fun startGame() {
        // genera un mazo nuevo al comenzar la partida
        _uiState.value = dealNewRound(createShuffledDeck())
    }

    fun hitPlayer() {
        val current = _uiState.value
        if (current.gameOver || current.playerStand) return
        if (current.deck.isEmpty()) return

        // roba una carta, actualiza la mano y revisa si el jugador se paso
        val drawn = current.deck.first()
        val playerHand = current.playerHand + drawn
        val deck = current.deck.drop(1)
        val playerScore = handValue(playerHand)

        if (playerScore > 21) {
            // la ronda termina si el jugador se pasa de 21
            HistoryRepository.add(
                HistoryRepository.createEntry(
                    winnerName = "Crupier",
                    loserName = "Jugador",
                    winningHand = current.dealerHand.joinToString(", ") { "${it.rank.displayName} de ${it.suit.displayName}" }
                )
            )
            _uiState.value = current.copy(
                deck = deck,
                cardsRemaining = deck.size,
                playerHand = playerHand,
                playerScore = playerScore,
                gameOver = true,
                dealerRevealed = true,
                showMotivation = true,
                message = "Te pasaste. Gana el crupier"
            )
            return
        }

        _uiState.value = current.copy(
            deck = deck,
            cardsRemaining = deck.size,
            playerHand = playerHand,
            playerScore = playerScore,
            message = "Tu turno"
        )
    }

    fun stand() {
        val current = _uiState.value
        if (current.gameOver) return

        viewModelScope.launch {
            // el crupier roba cartas en automático hasta alcanzar 17 o mas
            var deck = current.deck
            val dealerHand = current.dealerHand.toMutableList()
            var dealerScore = handValue(dealerHand)

            while (dealerScore < 17 && deck.isNotEmpty()) {
                delay(1000)
                val drawn = deck.first()
                deck = deck.drop(1)
                dealerHand.add(drawn)
                dealerScore = handValue(dealerHand)
                _uiState.value = current.copy(
                    deck = deck,
                    cardsRemaining = deck.size,
                    dealerHand = dealerHand.toList(),
                    playerScore = handValue(current.playerHand),
                    dealerScore = dealerScore,
                    playerStand = true,
                    gameOver = false,
                    dealerRevealed = false,
                    message = "Crupier roba..."
                )
            }

            val playerScore = handValue(current.playerHand)
            val result = decideResult(playerScore, dealerScore)
            val winnerName = when {
                playerScore > 21 -> "Crupier"
                dealerScore > 21 -> "Jugador"
                playerScore > dealerScore -> "Jugador"
                dealerScore > playerScore -> "Crupier"
                else -> "Empate"
            }

            if (winnerName != "Empate") {
                // se guarda solo el resultado final.
                val loserName = if (winnerName == "Jugador") "Crupier" else "Jugador"
                val winningHand = if (winnerName == "Jugador") {
                    current.playerHand.joinToString(", ") { "${it.rank.displayName} de ${it.suit.displayName}" }
                } else {
                    dealerHand.joinToString(", ") { "${it.rank.displayName} de ${it.suit.displayName}" }
                }
                HistoryRepository.add(
                    HistoryRepository.createEntry(
                        winnerName = winnerName,
                        loserName = loserName,
                        winningHand = winningHand
                    )
                )
            }

            _uiState.value = current.copy(
                deck = deck,
                cardsRemaining = deck.size,
                dealerHand = dealerHand.toList(),
                playerScore = playerScore,
                dealerScore = dealerScore,
                playerStand = true,
                gameOver = true,
                dealerRevealed = true,
                showMotivation = winnerName == "Crupier",
                message = result
            )
        }
    }

    fun continueRound() {
        val current = _uiState.value
        if (!current.gameOver) return
        if (current.deck.size < 4) {
            _uiState.value = BlackjackUiState(
                deck = current.deck,
                cardsRemaining = current.deck.size,
                message = "No quedan cartas suficientes. Reinicia la partida"
            )
            return
        }

        val nextRound = dealNewRound(current.deck)
        _uiState.value = nextRound
    }

    fun resetGame() {
        _uiState.value = dealNewRound(createShuffledDeck())
    }

    private fun dealNewRound(deck: List<PlayingCard>): BlackjackUiState {
        // Reparte dos cartas entre jugador y crupier.
        var remaining = deck
        val playerHand = mutableListOf<PlayingCard>()
        val dealerHand = mutableListOf<PlayingCard>()

        repeat(2) {
            val playerDraw = remaining.first()
            remaining = remaining.drop(1)
            playerHand.add(playerDraw)
            val dealerDraw = remaining.first()
            remaining = remaining.drop(1)
            dealerHand.add(dealerDraw)
        }

        return BlackjackUiState(
            deck = remaining,
            cardsRemaining = remaining.size,
            playerHand = playerHand,
            dealerHand = dealerHand,
            playerStand = false,
            gameOver = false,
            message = "Tu turno",
            playerScore = handValue(playerHand),
            dealerScore = handValue(dealerHand),
            dealerRevealed = false,
            showMotivation = false
        )
    }

    private fun createShuffledDeck(): List<PlayingCard> {
        val cards = buildList {
            CardSuit.entries.forEach { suit ->
                CardRank.entries.forEach { rank ->
                    add(
                        PlayingCard(
                            suit = suit,
                            rank = rank,
                            drawableRes = cardDrawableRes(suit, rank)
                        )
                    )
                }
            }
        }
        return cards.shuffled(Random.Default)
    }

    private fun cardDrawableRes(suit: CardSuit, rank: CardRank): Int {
        val suffix = when (rank) {
            CardRank.ACE -> "as"
            CardRank.TWO -> "dos"
            CardRank.THREE -> "tres"
            CardRank.FOUR -> "cuatro"
            CardRank.FIVE -> "cinco"
            CardRank.SIX -> "seis"
            CardRank.SEVEN -> "siete"
            CardRank.EIGHT -> "ocho"
            CardRank.NINE -> "nueve"
            CardRank.TEN -> "diez"
            CardRank.JACK -> "j"
            CardRank.QUEEN -> "q"
            CardRank.KING -> "k"
        }

        return when (suit) {
            CardSuit.HEARTS -> getRes("corazon$suffix")
            CardSuit.DIAMONDS -> getRes("diamante$suffix")
            CardSuit.CLUBS -> getRes("trebol$suffix")
            CardSuit.SPADES -> getRes("espada$suffix")
        }
    }

    private fun getRes(name: String): Int {
        return try {
            com.example.proyectofinal.R.drawable::class.java.getField(name).getInt(null)
        } catch (_: Exception) {
            com.example.proyectofinal.R.drawable.formas
        }
    }

    private fun handValue(hand: List<PlayingCard>): Int {
        // los ases valen 11 por defecto, pero bajan a 1 si hace falta
        var total = 0
        var aces = 0

        hand.forEach { card ->
            total += when (card.rank) {
                CardRank.ACE -> {
                    aces++
                    11
                }
                else -> card.rank.baseValue
            }
        }

        while (total > 21 && aces > 0) {
            total -= 10
            aces--
        }

        return total
    }

    private fun decideResult(playerScore: Int, dealerScore: Int): String {
        return when {
            playerScore > 21 -> "Gana el crupier"
            dealerScore > 21 -> "Gana el jugador"
            playerScore > dealerScore -> "Gana el jugador"
            dealerScore > playerScore -> "Gana el crupier"
            else -> "Empate"
        }
    }
}

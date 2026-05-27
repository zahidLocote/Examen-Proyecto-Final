package com.example.proyectofinal.game

data class BlackjackUiState(
    val deck: List<PlayingCard> = emptyList(),
    val cardsRemaining: Int = 0,
    val playerHand: List<PlayingCard> = emptyList(),
    val dealerHand: List<PlayingCard> = emptyList(),
    val playerStand: Boolean = false,
    val gameOver: Boolean = false,
    val message: String = "Presiona Jugar para iniciar",
    val playerScore: Int = 0,
    val dealerScore: Int = 0,
    val dealerRevealed: Boolean = false,
    val showMotivation: Boolean = false
)

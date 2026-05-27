package com.example.proyectofinal.game

import androidx.annotation.DrawableRes
import com.example.proyectofinal.R

enum class CardSuit(val displayName: String, @DrawableRes val iconRes: Int) {
    HEARTS("Corazon", R.drawable.corazonas),
    DIAMONDS("Diamante", R.drawable.diamanteas),
    CLUBS("Trebol", R.drawable.trebolas),
    SPADES("Espada", R.drawable.espadaas)
}

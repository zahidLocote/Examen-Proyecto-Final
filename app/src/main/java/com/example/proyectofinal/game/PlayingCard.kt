package com.example.proyectofinal.game

import androidx.annotation.DrawableRes

data class PlayingCard(
    val suit: CardSuit,
    val rank: CardRank,
    @DrawableRes val drawableRes: Int
)

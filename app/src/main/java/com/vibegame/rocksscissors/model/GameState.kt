package com.vibegame.rocksscissors.model

data class GameState(
    val playerMove: GameMove? = null,
    val aiMove: GameMove? = null,
    val result: GameResult? = null,
    val playerScore: Int = 0,
    val aiScore: Int = 0,
    val drawCount: Int = 0
)

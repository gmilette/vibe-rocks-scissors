package com.vibegame.rocksscissors.model

enum class GameMove(val displayName: String, val emoji: String) {
    VIBE("Vibe", "✨"),
    ROCK("Rock", "🪨"),
    SCISSORS("Scissors", "✂️");

    fun beats(other: GameMove): Boolean {
        return when (this) {
            VIBE -> other == ROCK      // Vibe covers Rock
            ROCK -> other == SCISSORS  // Rock crushes Scissors
            SCISSORS -> other == VIBE  // Scissors cut Vibe
        }
    }

    companion object {
        fun random(): GameMove = values().random()
    }
}

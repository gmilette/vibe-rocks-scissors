package com.vibegame.rocksscissors.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.vibegame.rocksscissors.model.GameMove
import com.vibegame.rocksscissors.model.GameResult
import com.vibegame.rocksscissors.model.GameState

class GameViewModel : ViewModel() {
    var gameState by mutableStateOf(GameState())
        private set

    fun playMove(playerMove: GameMove) {
        val aiMove = GameMove.random()
        val result = determineResult(playerMove, aiMove)

        gameState = gameState.copy(
            playerMove = playerMove,
            aiMove = aiMove,
            result = result,
            playerScore = if (result == GameResult.WIN) gameState.playerScore + 1 else gameState.playerScore,
            aiScore = if (result == GameResult.LOSE) gameState.aiScore + 1 else gameState.aiScore,
            drawCount = if (result == GameResult.DRAW) gameState.drawCount + 1 else gameState.drawCount
        )
    }

    fun resetGame() {
        gameState = gameState.copy(
            playerMove = null,
            aiMove = null,
            result = null
        )
    }

    fun resetScore() {
        gameState = GameState()
    }

    private fun determineResult(playerMove: GameMove, aiMove: GameMove): GameResult {
        return when {
            playerMove == aiMove -> GameResult.DRAW
            playerMove.beats(aiMove) -> GameResult.WIN
            else -> GameResult.LOSE
        }
    }
}

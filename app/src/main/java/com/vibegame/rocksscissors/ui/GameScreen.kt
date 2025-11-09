package com.vibegame.rocksscissors.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vibegame.rocksscissors.model.GameMove
import com.vibegame.rocksscissors.model.GameResult
import com.vibegame.rocksscissors.ui.theme.*
import com.vibegame.rocksscissors.viewmodel.GameViewModel

@Composable
fun GameScreen(viewModel: GameViewModel) {
    val gameState = viewModel.gameState

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Title and Rules
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(
                text = "VIBE ROCKS SCISSORS",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "✨ covers 🪨  •  🪨 crushes ✂️  •  ✂️ cuts ✨",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )
        }

        // Score Board
        ScoreBoard(
            playerScore = gameState.playerScore,
            aiScore = gameState.aiScore,
            drawCount = gameState.drawCount
        )

        // Game Result Display
        AnimatedContent(
            targetState = gameState.result,
            transitionSpec = {
                fadeIn(animationSpec = tween(300)) +
                        scaleIn(initialScale = 0.8f) togetherWith
                        fadeOut(animationSpec = tween(300))
            },
            label = "result_animation"
        ) { result ->
            when (result) {
                GameResult.WIN -> ResultDisplay("YOU WIN!", WinColor, gameState)
                GameResult.LOSE -> ResultDisplay("AI WINS!", LoseColor, gameState)
                GameResult.DRAW -> ResultDisplay("IT'S A DRAW!", DrawColor, gameState)
                null -> Text(
                    text = "Choose your move!",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
            }
        }

        // Move Buttons
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(bottom = 32.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                MoveButton(
                    move = GameMove.VIBE,
                    onClick = { viewModel.playMove(GameMove.VIBE) },
                    isSelected = gameState.playerMove == GameMove.VIBE,
                    modifier = Modifier.weight(1f)
                )
                MoveButton(
                    move = GameMove.ROCK,
                    onClick = { viewModel.playMove(GameMove.ROCK) },
                    isSelected = gameState.playerMove == GameMove.ROCK,
                    modifier = Modifier.weight(1f)
                )
                MoveButton(
                    move = GameMove.SCISSORS,
                    onClick = { viewModel.playMove(GameMove.SCISSORS) },
                    isSelected = gameState.playerMove == GameMove.SCISSORS,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Action Buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                if (gameState.result != null) {
                    Button(
                        onClick = { viewModel.resetGame() },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Text("Play Again")
                    }
                }
                OutlinedButton(
                    onClick = { viewModel.resetScore() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Reset Score")
                }
            }
        }
    }
}

@Composable
fun ScoreBoard(playerScore: Int, aiScore: Int, drawCount: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            ScoreItem("YOU", playerScore, MaterialTheme.colorScheme.primary)
            ScoreItem("DRAWS", drawCount, MaterialTheme.colorScheme.tertiary)
            ScoreItem("AI", aiScore, MaterialTheme.colorScheme.error)
        }
    }
}

@Composable
fun ScoreItem(label: String, score: Int, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = score.toString(),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = color
        )
    }
}

@Composable
fun ResultDisplay(message: String, color: Color, gameState: com.vibegame.rocksscissors.model.GameState) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(16.dp)
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = color
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(32.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MoveDisplay("You", gameState.playerMove)
            Text(
                text = "VS",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            MoveDisplay("AI", gameState.aiMove)
        }
    }
}

@Composable
fun MoveDisplay(label: String, move: GameMove?) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
        )
        Text(
            text = move?.emoji ?: "?",
            fontSize = 48.sp
        )
        Text(
            text = move?.displayName ?: "",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
fun MoveButton(
    move: GameMove,
    onClick: () -> Unit,
    isSelected: Boolean,
    modifier: Modifier = Modifier
) {
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.1f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "scale_animation"
    )

    val backgroundColor = when (move) {
        GameMove.VIBE -> VibeColor
        GameMove.ROCK -> RockColor
        GameMove.SCISSORS -> ScissorsColor
    }

    Button(
        onClick = onClick,
        modifier = modifier
            .aspectRatio(1f)
            .scale(scale),
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor
        ),
        shape = RoundedCornerShape(16.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = if (isSelected) 8.dp else 4.dp
        ),
        border = if (isSelected) BorderStroke(3.dp, Color.White) else null
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = move.emoji,
                fontSize = 40.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = move.displayName,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}

package com.quizgame.View

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.calculator.ViewModel.QuizViewModel

@Composable
fun ScoreLayout(viewModel: QuizViewModel)
{
    val score by viewModel.Score.collectAsStateWithLifecycle()
    Column()
    {
        Text("Score : " + score.score + " / 5")
        TextButton(onClick = { viewModel.RestartQuiz() }) { Text("Rejouer") }
    }
}

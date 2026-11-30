package com.quizgame.View

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.calculator.ViewModel.QuizViewModel

@Composable
fun AnswerLayout(viewModel: QuizViewModel)
{
    val quiz by viewModel.CurrentQuiz.collectAsStateWithLifecycle()
    val answer : String = "Bonne réponse : " + quiz.answer
    val explication : String = "Explication : " + quiz.explication
    Column()
    {
        Text(answer)
        Text(explication)
        TextButton(onClick = { viewModel.NextQuiz() }) { Text("Suivant") }
    }
}

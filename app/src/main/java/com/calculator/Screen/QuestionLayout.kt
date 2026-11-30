package com.quizgame.View

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.calculator.ViewModel.QuizViewModel

@Composable
fun QuestionsLayout(viewModel: QuizViewModel)
{
    val quiz by viewModel.CurrentQuiz.collectAsStateWithLifecycle()
    var selectedAnswer by remember(quiz) { mutableStateOf("") }

    Column()
    {
        Text(quiz.question)
        Spacer(Modifier.height(20.dp))
        TextButton(onClick = { selectedAnswer = quiz.choice1 }) {
            Text( quiz.choice1)
        }
        TextButton(onClick = { selectedAnswer = quiz.choice2 }) {
            Text(quiz.choice2)
        }
        TextButton(onClick = { selectedAnswer = quiz.choice3 }) {
            Text(quiz.choice3)
        }
        Spacer(Modifier.height(20.dp))
        Button(
            onClick = { viewModel.CheckAnswer(selectedAnswer, quiz.answer) },
            enabled = selectedAnswer.isNotEmpty()
        ) {
            Text("Valider")
        }
    }
}

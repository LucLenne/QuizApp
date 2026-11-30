package com.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.calculator.ViewModel.QuizViewModel
import com.calculator.ui.theme.CalculatorTheme
import com.quizgame.View.AnswerLayout
import com.quizgame.View.QuestionsLayout
import com.quizgame.View.ScoreLayout

class MainActivity : ComponentActivity()
{
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val viewModel = ViewModelProvider(this)[QuizViewModel::class.java]
        setContent {
            CalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
                        val step by viewModel.Step.collectAsStateWithLifecycle()
                        when (step) {
                            0 -> QuestionsLayout(viewModel)
                            1 -> AnswerLayout(viewModel)
                            2 -> ScoreLayout(viewModel)
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GamePreview()
{
    CalculatorTheme {
        QuestionsLayout(QuizViewModel())
    }
}

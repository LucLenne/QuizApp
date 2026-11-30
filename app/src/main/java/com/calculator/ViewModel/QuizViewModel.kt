package com.calculator.ViewModel

import androidx.lifecycle.ViewModel
import com.quizgame.Model.AddPoint
import com.quizgame.Model.ClearScore
import com.quizgame.Model.QuestionModel
import com.quizgame.Model.ScoreModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class QuizViewModel : ViewModel()
{
    private val quizList = listOf(
        QuestionModel(
            "Combien de pattes ont les chiens ?",
            "2", "3", "4",
            "4",
            "Le chien est un animal quadrupède"
        ),
        QuestionModel(
            "Combien de pattes ont les araignées ?",
            "6", "8", "10",
            "8",
            "Les araignées sont des arachnides"
        ),
        QuestionModel(
            "Quelle est la vitesse de l'oiseau le plus rapide ?",
            "200km/h", "250km/h", "300km/h",
            "300km/h",
            "Le faucon peut dépasser les 300 km/h en piqué"
        ),
        QuestionModel(
            "Quelle est le poids moyen d'un éléphant",
            "2t", "4t", "6t",
            "4t",
            "Ils est l'animal le plus plus dans la savane"
        ),
        QuestionModel(
            "Quelle est le 100m le plus rapide l'histoire ? ",
            "9,46s", "9,52s", "9.58s",
            "9.58s",
            "Le record a était fait par Usain Bolt"
        )
    )

    private val _currentQuiz = MutableStateFlow(quizList[0])
    val CurrentQuiz: StateFlow<QuestionModel> = _currentQuiz.asStateFlow()

    private val _score = MutableStateFlow(ScoreModel(0))
    val Score: StateFlow<ScoreModel> = _score.asStateFlow()

    private val _step = MutableStateFlow(0)
    val Step: StateFlow<Int> = _step.asStateFlow()

    var indexQuiz = 0

    fun CheckAnswer(userAnswer : String, answer : String)
    {
        if (userAnswer == answer)
            _score.value = _score.value.AddPoint()
        _step.value = 1
    }

    fun NextQuiz()
    {
        indexQuiz += 1
        if (indexQuiz < quizList.size) {
            _currentQuiz.value = quizList[indexQuiz]
            _step.value = 0
        } else {
            _step.value = 2
        }
    }

    fun RestartQuiz()
    {
        indexQuiz = 0
        _score.value = _score.value.ClearScore()
        _currentQuiz.value = quizList[0]
        _step.value = 0
    }
}

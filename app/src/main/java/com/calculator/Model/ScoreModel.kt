package com.quizgame.Model

data class ScoreModel(
    val score : Int
)

fun ScoreModel.AddPoint(): ScoreModel = copy(score = score + 1)
fun ScoreModel.ClearScore(): ScoreModel = copy(score = 0)

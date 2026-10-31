package com.alexander.chapter10.exercise04

class MusicScore(val title: String){
    fun printScore(){
        println("Слушаем: $title")
    }
}

fun MusicScore.printLoud(){
    return println("СЛУШАЕМ: ${this.title.uppercase()}")
}

fun runExtensionExercise04() {
    val score = MusicScore("Мелодия До мажор")
    score.printScore()
    score.printLoud()
}
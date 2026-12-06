package com.alexander.chapter20.model

interface Answerable {
    val correctAnswer: Note
    fun isCorrect(userAnswer: Note): Boolean
}
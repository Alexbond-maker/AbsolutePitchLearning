package com.alexander.chapter18.model

interface Answerable {
    val correctAnswer: Note
    fun isCorrect(userAnswer: Note): Boolean
}
package com.alexander.chapter19.model

interface Answerable {
    val correctAnswer: Note
    fun isCorrect(userAnswer: Note): Boolean
}
package com.alexander.chapter15.model

interface Answerable {
    val correctAnswer: Note
    fun isCorrect(userAnswer: Note): Boolean
}
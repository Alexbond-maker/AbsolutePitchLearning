package com.alexander.chapter13.model

interface Answerable {
    val correctAnswer: Note
    fun isCorrect(userAnswer: Note): Boolean
}
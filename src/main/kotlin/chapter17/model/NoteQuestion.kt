package com.alexander.chapter17.model

class NoteQuestion(override val correctAnswer: Note) : Question {
    override fun isCorrect(userAnswer: Note): Boolean = correctAnswer == userAnswer
}
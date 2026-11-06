package com.alexander.chapter15.question

import com.alexander.chapter15.model.Note
import com.alexander.chapter15.model.Question

class NoteQuestion(override val correctAnswer: Note) : Question {
    override fun isCorrect(userAnswer: Note): Boolean = correctAnswer == userAnswer
}
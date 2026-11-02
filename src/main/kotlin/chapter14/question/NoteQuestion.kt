package com.alexander.chapter14.question

import com.alexander.chapter14.model.Note
import com.alexander.chapter14.model.Question

class NoteQuestion(override val correctAnswer: Note) : Question {
    override fun isCorrect(userAnswer: Note): Boolean = correctAnswer == userAnswer
}
package com.alexander.chapter13.question

import com.alexander.chapter13.model.Note
import com.alexander.chapter13.model.Question

class NoteQuestion(override val correctAnswer: Note) : Question {
    override fun isCorrect(userAnswer: Note): Boolean = correctAnswer == userAnswer
}
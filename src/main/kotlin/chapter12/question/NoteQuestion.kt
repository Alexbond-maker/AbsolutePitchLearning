package chapter12.question

import chapter12.model.Note

class NoteQuestion(override val correctAnswer: Note) : Question {
    override fun isCorrect(userAnswer: Note): Boolean = correctAnswer == userAnswer
}
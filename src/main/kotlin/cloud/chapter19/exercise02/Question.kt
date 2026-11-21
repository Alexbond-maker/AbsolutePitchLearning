package com.alexander.cloud.chapter19.exercise02
interface Answerable<out Answer> {
    val correctAnswer: Answer
}

interface AnswerChecker<in Answer> {
    fun isCorrect(userAnswer: Answer): Boolean
}

data class Question<Answer>(override val correctAnswer: Answer): Answerable<Answer>, AnswerChecker<Answer> {
    override fun isCorrect(userAnswer: Answer): Boolean = this.correctAnswer == userAnswer
}
open class Sound
data class Note(val name: String): Sound()
data class Interval(val semitone: Int): Sound()

fun printCorrectAnswer(question: Answerable<Sound>) {
    println(question.correctAnswer)
}

fun checkNote(checker: AnswerChecker<Note>, userAnswer: Note) {
    println(checker.isCorrect(userAnswer))
}

fun checkSound(checker: AnswerChecker<Sound>, userAnswer: Sound) {
    println(checker.isCorrect(userAnswer))
}

fun main() {
    val note = Note("A")
    val interval = Interval(semitone = 1)
    val questByNote = Question<Note>(note)
    val questByInterval = Question<Interval>(interval)

    val question: Question<Sound> = Question(Note("A"))
    checkNote(question, note)
    checkNote(question, Note("B"))
    val noteQuestion: Question<Note> = Question(Note("A"))
    // checkSound(noteQuestion, note)

    printCorrectAnswer(questByNote)
    printCorrectAnswer(questByInterval)
}
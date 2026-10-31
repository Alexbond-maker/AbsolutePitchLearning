package chapter12.exercise06

import com.alexander.chapter04.exercise01.Note

interface Answerable {
    val correctAnswer: Note
    fun isCorrect(userAnswer: Note): Boolean
}
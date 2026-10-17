package com.alexander.chapter08.exercise12

import com.alexander.chapter04.exercise01.Note
import com.alexander.chapter04.exercise01.NoteName
import com.alexander.chapter04.exercise01.Octave

class Statistics {
    private val mistakesCounter: MutableMap<Note, Int> = mutableMapOf()
    val mistakes: Map<Note, Int> get() = mistakesCounter
    fun recordMistake(note: Note) {
        mistakesCounter[note] = (mistakesCounter[note] ?: 0) + 1
    }

    fun mistakesOf(note: Note): Int = mistakesCounter[note] ?: 0
    fun totalMistakes(): Int = mistakesCounter.values.sum()

    fun topMistakes(limit: Int): List<Pair<Note, Int>> = mistakesCounter.entries.sortedByDescending { it.value }
            .take(limit)
            .map{ it.key to it.value }

}

fun runCollectionsExercise12(){
    val statistic = Statistics()

    val c4 = Note(NoteName.C, Octave.ONE_LINE_OCTAVE)
    val d4 = Note(NoteName.D, Octave.ONE_LINE_OCTAVE)


    statistic.recordMistake(c4)
    statistic.recordMistake(c4)
    statistic.recordMistake(c4)

    statistic.recordMistake(d4)
    statistic.recordMistake(d4)

    println("Все ошибки: ${statistic.mistakes}")
    println("Ошибок по C4: ${statistic.mistakesOf(c4)}")
    println("Всего разных нот с ошибками: ${statistic.mistakes.size}")
    println("Ошибок по D4: ${statistic.mistakesOf(d4)}")
    println("Топ 2: ${statistic.topMistakes(2)}")
    println("Сумма всех ошибок: ${statistic.totalMistakes()}")
}
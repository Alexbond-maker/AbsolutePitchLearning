package com.alexander.chapter16.statistics

import com.alexander.chapter16.model.Note
import com.alexander.chapter16.session.GameEvent


open class Statistics {
    protected var correct: Int = 0
        private set
    protected var wrong: Int = 0
        private set
    private val mistakesCounter = mutableMapOf<Note, Int>()

    fun recordMistake(note: Note) {
        mistakesCounter[note] = (mistakesCounter[note] ?: 0) + 1
    }

    fun topMistakes(limit: Int): List<Pair<Note, Int>> =
        mistakesCounter.entries
            .asSequence()
            .sortedByDescending { it.value }
            .take(limit)
            .map { it.toPair() }
            .toList()

    fun incrementCorrect() = correct++
    fun incrementWrong() = wrong++
    fun getResult(): GameResult = GameResult(correct, wrong)


    override fun toString(): String {
        return "Statistic(correct=$correct, wrong=$wrong)"
    }
}
package com.alexander.chapter13.statistics

import com.alexander.chapter13.model.Note

class Statistics() {
    var correct: Int = 0
        private set
    var wrong: Int = 0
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

    override fun toString(): String {
        return "Statistic(correct=$correct, wrong=$wrong)"
    }
}
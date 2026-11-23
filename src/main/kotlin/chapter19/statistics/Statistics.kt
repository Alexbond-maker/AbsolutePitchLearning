package com.alexander.chapter19.statistics

import com.alexander.chapter19.model.Note

class Counter<T> {
    private val mistakesCounter = mutableMapOf<T, Int>()
    fun increment(item: T){
        // Если элемент уже есть в мапе, то увеличиваем счётчик на 1
        // Если такого элемента в мапе нет, при попытке получить значение mistakesCounter[item] она вернёт null и тогда
        // по ключу item будет записано значение 0 + 1 = 1.
        mistakesCounter[item] = (mistakesCounter[item] ?: 0) + 1
    }

    fun top(limit: Int): List<Pair<T, Int>> =
        mistakesCounter.toList()
            .sortedByDescending { (_, count) -> count }
            .take(limit)

}

class Statistics {
    private val counter: Counter<Note> = Counter()
    private var correct: Int = 0
    private var wrong: Int = 0

    fun recordMistake(note: Note) {
        counter.increment(note)
    }

    fun topMistakes(limit: Int): List<Pair<Note, Int>> =
        counter.top(limit)

    fun incrementCorrect() = correct++
    fun incrementWrong() = wrong++
    fun getResult(): GameResult = GameResult(correct, wrong)


    override fun toString(): String {
        return "Statistic(correct=$correct, wrong=$wrong)"
    }
}
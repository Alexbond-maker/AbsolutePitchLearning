package com.alexander.chapter09.exercise03

import com.alexander.chapter04.exercise01.Octave

fun runCollectionsExercise15() {
    recordMistake("C4")
    recordMistake("C4")
    recordMistake("D4")
    recordMistake("C4")

    // Часть 2. getOrPut для списков — аккумулятор
    val byOctave: MutableMap<Int, MutableList<String>> = mutableMapOf()
    val notes = listOf("C4", "D4", "E4", "C5", "D5", "C2")
    for (note in notes) {
        val octave = note.last().digitToInt()
        byOctave.getOrPut(octave) { mutableListOf() }.add(note)
    }
    println(byOctave)

    // Часть 3. merge — второй способ считать
    countUp("C4")
    countUp("C4")
    countUp("D4")
    countUp("C4")

    println(count)

    // Часть 4. filterKeys и filterValues
    val filtered = count.filterKeys { it.startsWith("C") }
    val popular = count.filterValues { it >= 2 }
    println("Записи, ключи которых начинаются с буквы \"C\": $filtered")
    println("Записи, значения которых больше или равны 2: $popular")

    // Проверь на своих данных. Сравни с обычным filter { ... }:
    val filtered1 = count.filterKeys { it.startsWith("C") }
    val filtered2 = count.filter { (key, _) -> key.startsWith("C") }
    println("filtered1 == filtered2 = ${filtered1 == filtered2}")

    // Часть 5. Комбинация — счётчик через getOrPut и merge
    val notesPart5 = listOf("C4", "C4", "D4", "E4", "C4", "D4")
    // Задание: посчитай, сколько раз встречается каждая нота, тремя способами:
    // Способ A — через getOrPut:
    val countA: MutableMap<String, Int> = mutableMapOf()
    for (note in notesPart5) {
        countA[note] = countA.getOrPut(note) { 0 } + 1
    }
    println("countA = $countA")
    // Способ B — через merge:
    val countB: MutableMap<String, Int> = mutableMapOf()
    for (note in notesPart5) {
        countB.merge(note, 1) { old, new -> old + new }
    }
    println("countB = $countB")
    // Способ C — через groupingBy + eachCount (из 9.2):

    val countC = notesPart5.groupingBy { it }.eachCount()
    println("countC = $countC")
    // Проверь, что все три дают одинаковый результат: {C4=3, D4=2, E4=1}
}

// Часть 3. merge — второй способ считать
//merge(key, value) { old, new -> ... }:
//
//Если ключа нет — положит value.
//
//Если ключ есть — вызовет лямбду с текущим (old) и новым (value) значениями и сохранит результат.
val count: MutableMap<String, Int> = mutableMapOf()
fun countUp(note: String) {
    count.merge(note, 1) { old, new -> old + new }
}

// =========================================================================================================
val mistakes = mutableMapOf<String, Int>()

fun recordMistake(note: String) {
    mistakes[note] = mistakes.getOrPut(note) { 0 } + 1
    println(mistakes[note])
}







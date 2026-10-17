package com.alexander.chapter08.exercise09

fun runCollectionsExercise09() {
    // Дано
    val notes = listOf("C4", "D4", "E4", "F4", "G4", "A4", "B4", "C5", "D5")

    // Оставьте только ноты октавы 4 — те, что заканчиваются на "4".
    val octave4 = notes.filter { it.last() == '4' }
    println(octave4)

    // Преобразуйте все ноты в имя без октавы: "C4" → "C". Подсказка: it.dropLast(1).
    val noteNames = notes.map { it.dropLast(1) }
    println(noteNames)
    // Найдите все ноты "C" в любой октаве. Подсказка: filter { it.startsWith("C") }.
    val noteC = notes.filter { it.startsWith("C") }
    println(noteC)
    // Уникальные имена без октав через distinct()
    val uniqueNames = notes.map { it.dropLast(1) }.distinct()
    println(uniqueNames)

    // Отсортируйте имена по алфавиту.
    val sortNames = notes.map { it.dropLast(1) }.sorted()
    println(sortNames)

    // Объедините: уникальные имена нот октавы 4, отсортированные.
    val uniqueNamesOctave4 = notes.filter{it.last() == '4'}.map{it.dropLast(1)}.sorted()
    println("Задание 6: $uniqueNamesOctave4")

    /*Преобразуйте каждую ноту в пару "имя" to "октава": "C4" → "C" to "4".
    Подсказка: it.dropLast(1) to it.last().toString().*/
    val pairNameOctave = notes.map { it.dropLast(1) to it.last().toString() }
    println(pairNameOctave)

    // Проверьте длину каждой ноты через map { it.length } — что получилось?
    val lengthNotes = notes.map { it.length }
    println(lengthNotes) // [2, 2, 2, 2, 2, 2, 2, 2, 2]— все ноты имеют длину 2
}
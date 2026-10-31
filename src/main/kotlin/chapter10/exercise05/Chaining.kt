package com.alexander.chapter10.exercise05

import com.alexander.chapter04.exercise01.Note
import com.alexander.chapter10.exercise01.toNote

/*Функция: fun List<String>.filterBlackNotes(): List<Note>

Логика:

Преобразуй каждую строку в ноту через toNote().
Отфильтруй null (используй filterNotNull()).
Отфильтруй те, у которых свойство .isBlack равно true.*/
val Note.isBlack: Boolean
    get() = this.name.isBlack

fun List<String>.filterBlackNotes(): List<Note>{
    return this.mapNotNull { it.toNote() }.filter{ it.isBlack }
}

fun runExtensionExercise05() {
    val input = listOf("C4", "C#4", "D4", "D#4", "E4")
    println(input.filterBlackNotes()) // [C#4, D#4]
}
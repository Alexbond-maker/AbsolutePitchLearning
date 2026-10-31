package com.alexander.chapter11.exercise06

import com.alexander.chapter04.exercise02.MusicTheory
import com.alexander.chapter10.exercise01.toNote

/*Создай файл ChainExercise.kt.
Задача: Создай список строк val inputs = listOf("C4", "X9", "A#3").
Напиши функцию, которая с помощью цепочки mapNotNull { it.toNote() } получает список нот,
а затем для каждой ноты (через forEach) использует let для вывода её частоты
(используй MusicTheory.frequencyOf(it.midiNumber)).*/

val inputs = listOf("C4", "X9", "A#3")

fun List<String>.parseAndPrintFrequencies() {
    mapNotNull { it.toNote() }
        .forEach { note -> println("Нота $note имеет частоту: ${MusicTheory.frequencyOf(note.midiNumber)}") }
}

fun runChapter11Exercise06(){
    inputs.parseAndPrintFrequencies()
}
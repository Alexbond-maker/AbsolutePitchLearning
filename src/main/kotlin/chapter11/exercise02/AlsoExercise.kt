package com.alexander.chapter11.exercise02

import com.alexander.chapter04.exercise01.Note
import kotlin.random.Random

fun generateNoteAndLog(): Note?{
    return Note.fromMidiNumber(kotlin.random.Random.nextInt(60, 72))
        ?.also { println("Сгенерирована нота: $it") }
}

fun runChapter11Exercise02() {
    val note = generateNoteAndLog()
    println("Результат функции: $note")
}
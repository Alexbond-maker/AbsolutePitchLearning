package com.alexander.chapter10.exercise03

import com.alexander.chapter04.exercise01.Note
import com.alexander.chapter04.exercise01.NoteName
import com.alexander.chapter04.exercise01.Octave
import com.alexander.chapter10.exercise01.toNote


/*Функция: fun String?.toNoteOrDefault(): Note

Логика: если this == null, вернуть Note(NoteName.C, Octave.ONE_LINE_OCTAVE) (до-мажор первой октавы).
Иначе вызвать toNote() (из задания 10.1) и, если там null, тоже вернуть C4.*/

fun String?.toNoteOrDefault(): Note {
    return this?.let {
        it.toNote() ?: Note(NoteName.C, Octave.ONE_LINE_OCTAVE)
    } ?: Note(NoteName.C, Octave.ONE_LINE_OCTAVE)
}

fun runExtensionExercise03() {

    val validInput: String? = "D4"
    val invalidInput: String? = null
    val garbageInput: String? = "XYZ"

    println(validInput.toNoteOrDefault())   // D4
    println(invalidInput.toNoteOrDefault()) // C4
    println(garbageInput.toNoteOrDefault()) // C4

}
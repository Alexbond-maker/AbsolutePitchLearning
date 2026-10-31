package com.alexander.chapter10.exercise02

import com.alexander.chapter04.exercise01.Note
import com.alexander.chapter04.exercise01.NoteName
import com.alexander.chapter04.exercise01.Octave

val Note.isBlack: Boolean
    get() = this.name.isBlack

fun runExtensionExercise02() {
    val c4 = Note(NoteName.C, octave = Octave.ONE_LINE_OCTAVE)
    val cSharp4 = Note(NoteName.C_SHARP, octave = Octave.TWO_LINE_OCTAVE)

    println(c4.isBlack)
    println(cSharp4.isBlack)
}
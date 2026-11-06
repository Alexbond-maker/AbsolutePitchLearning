package com.alexander.chapter15

import com.alexander.chapter15.session.TrainingSession
import com.alexander.chapter15.model.Octave
import com.alexander.chapter15.model.Note
import com.alexander.chapter15.model.NoteName


fun main(){
    TrainingSession.start()
    val c4 = Note(NoteName.C, Octave.ONE_LINE_OCTAVE)
    val c5 = c4.copy(octave = Octave.TWO_LINE_OCTAVE)
    println("Нота $c4 её октава: ${c4.octave} её миди номер: ${c4.midiNumber}")
    println("Нота $c5 её октава: ${c5.octave} её миди номер: ${c5.midiNumber}")

    val myNote = Note(NoteName.E, Octave.ONE_LINE_OCTAVE)

    val (name, octave) = myNote

    println("Название ноты: $name, номер октавы: ${octave.number}")
    val nextNote = Note(NoteName.F, Octave.ONE_LINE_OCTAVE)
    val (_, nextOctave) = nextNote
    println("Нота $nextNote принадлежит $nextOctave октаве.")
}
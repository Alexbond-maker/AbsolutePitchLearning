package com.alexander.chapter11.exercise05

import com.alexander.chapter04.exercise01.Note
import com.alexander.chapter04.exercise01.NoteName
import com.alexander.chapter04.exercise01.Octave

/*Задача: Напиши функцию printNoteInfo(note: Note).
Используй with(note) { ... } и выведи три строки:

println("Имя: $name")

println("Октава: ${octave.number}")

println("MIDI: $midiNumber")*/

fun printNoteInfo(note: Note){
    with(note){
        println("Имя: $name")
        println("Октава: ${octave.number}")
        println("MIDI: $midiNumber")
    }
}

fun runChapter11Exercise05(){
    val note1 = Note(NoteName.C_SHARP, Octave.TWO_LINE_OCTAVE)
    val note2 = Note(NoteName.G_SHARP, Octave.GREAT_OCTAVE)
    val note3 = Note(NoteName.F_SHARP, Octave.CONTRA_OCTAVE)

    printNoteInfo(note1)
    printNoteInfo(note2)
    printNoteInfo(note3)
}
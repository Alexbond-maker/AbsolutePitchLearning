package com.alexander.chapter11.exercise04

import com.alexander.chapter04.exercise01.Note
import com.alexander.chapter04.exercise01.NoteName
import com.alexander.chapter04.exercise01.Octave
import com.alexander.chapter10.exercise02.isBlack

fun getNoteDetails(note: Note): String{
    return note.run{
        "Нота $note находится в октаве ${octave.number}. Чёрная клавиша? $isBlack"
    }
}

fun runChapter11Exercise04(){
    val note1 = Note(NoteName.C, Octave.ONE_LINE_OCTAVE)
    val note2 = Note(NoteName.C_SHARP, Octave.TWO_LINE_OCTAVE)
    println(getNoteDetails(note1))
    println(getNoteDetails(note2))
}
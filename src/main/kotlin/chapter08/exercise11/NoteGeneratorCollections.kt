package com.alexander.chapter08.exercise11

import com.alexander.chapter04.exercise01.Note

fun generateRandomNote(
    lowestMidi: Int,
    highestMidi: Int,
    allowSharps: Boolean
): Note?{
    if(!(lowestMidi <= highestMidi && lowestMidi in 12..127 && highestMidi in 12..127)) return null

    val mListNotes = (lowestMidi..highestMidi).mapNotNull { Note.fromMidiNumber(it) }
        .filter{allowSharps || !it.name.isBlack}

    return mListNotes.randomOrNull()
}

fun runCollectionsExercise11() {
    println(generateRandomNote(60, 60, false))   // Note(C4) — единственная нота, всегда C4
    println(generateRandomNote(60, 60, true))    // Note(C4) — тоже C4 (только одна)
    println(generateRandomNote(60, 72, false))   // Случайная белая нота C4..C5
    println(generateRandomNote(61, 61, false))   // null — единственная нота чёрная, а диезы запрещены
    println(generateRandomNote(200, 210, true))  // null — всё вне MIDI
}
package com.alexander.chapter09.exercise01
import com.alexander.chapter04.exercise01.Note
import com.alexander.chapter04.exercise01.NoteName
import com.alexander.chapter04.exercise01.Octave


val notes: List<Note> = listOf(
    Note(NoteName.C, Octave.ONE_LINE_OCTAVE),   // C4, midi=60
    Note(NoteName.C_SHARP, Octave.ONE_LINE_OCTAVE),
    Note(NoteName.D, Octave.ONE_LINE_OCTAVE),   // D4, midi=62
    Note(NoteName.E, Octave.ONE_LINE_OCTAVE),   // E4, midi=64
    Note(NoteName.F, Octave.ONE_LINE_OCTAVE),   // F4, midi=65
    Note(NoteName.F_SHARP, Octave.ONE_LINE_OCTAVE),
    Note(NoteName.G, Octave.ONE_LINE_OCTAVE)    // G4, midi=67
)




fun runCollectionsExercise13(){
    // Часть 1. associateBy — построить словарь «нота по MIDI».
    val byMidi = notes.associateBy{ it.midiNumber }
    println(byMidi)
    println(byMidi[60])
    println(byMidi[62])
    println(byMidi[999])
    // Часть 2. associateWith — построить словарь «нота → является ли чёрной».
    val blackFlags = notes.associateWith{ it.name.isBlack }
    println(blackFlags)

    // Добавь в notes пару чёрных нот — C#4 и F#4 — и убедись, что обе конструкции работают:
    // ... добавь в список Note(NoteName.C_SHARP, Octave.ONE_LINE_OCTAVE)
//                        Note(NoteName.F_SHARP, Octave.ONE_LINE_OCTAVE)

    println(byMidi[61])          // должно быть C#4
    println(blackFlags[Note(NoteName.C_SHARP, Octave.ONE_LINE_OCTAVE)])  // true
    println(blackFlags[Note(NoteName.C, Octave.ONE_LINE_OCTAVE)])        // false
}
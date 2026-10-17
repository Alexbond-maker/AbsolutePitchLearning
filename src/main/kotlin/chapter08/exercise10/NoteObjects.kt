package com.alexander.chapter08.exercise10

import com.alexander.chapter04.exercise01.Note
import com.alexander.chapter04.exercise01.NoteName
import com.alexander.chapter04.exercise01.Octave

fun runCollectionsExercise10() {
    // 1. Создайте список notes из 7 Note: C4, D4, E4, F4, G4, A4, B4.
    val listNotesOctave4 = listOf(
        Note(NoteName.C, Octave.ONE_LINE_OCTAVE),
        Note(NoteName.C_SHARP, Octave.ONE_LINE_OCTAVE),
        Note(NoteName.D, Octave.ONE_LINE_OCTAVE),
        Note(NoteName.E, Octave.ONE_LINE_OCTAVE),
        Note(NoteName.F, Octave.ONE_LINE_OCTAVE),
        Note(NoteName.F_SHARP, Octave.ONE_LINE_OCTAVE),
        Note(NoteName.G, Octave.ONE_LINE_OCTAVE),
        Note(NoteName.A, Octave.ONE_LINE_OCTAVE),
        Note(NoteName.A_SHARP, Octave.ONE_LINE_OCTAVE),
        Note(NoteName.B, Octave.ONE_LINE_OCTAVE))

    // 2. Преобразуйте каждую ноту в строку через it.toString() → ["C4", "D4", ...].
    val notesToString = listNotesOctave4.map { it.toString() }
    println(notesToString)

    // 3. Отфильтруйте только чёрные клавиши (name.isBlack == true).
    // В этом списке их нет — добавьте C#4, F#4, A#4 в исходный список, и проверьте, что фильтр работает.
    val noteIsBlackKey = listNotesOctave4.filter { it.name.isBlack }
    println("Список нот с чёрными клавишами: $noteIsBlackKey")

    // 4. Получите список MIDI-номеров через it.midiNumber
    val midiNumbers = listNotesOctave4.map { it.midiNumber }
    println("Список миди номеров: $midiNumbers")

    // 5. Найдите самую высокую ноту по MIDI (maxByOrNull { it.midiNumber }).
    val theHighestNote = listNotesOctave4.maxByOrNull { it.midiNumber }
    println("Самая высокая нота в списке: $theHighestNote")

    // 6. Найдите самую низкую ноту.
    val theLowestNote = listNotesOctave4.minByOrNull { it.midiNumber }
    println("Самая низкая нота в списке: $theLowestNote")

    // 7. Средний MIDI-номер: map { it.midiNumber }.average().
    val averageNoteMidiNum = listNotesOctave4.map { it.midiNumber }.average().toInt()
    println("Средний миди номер в списке: $averageNoteMidiNum")

    // 8. Отсортируйте ноты по MIDI.
    val sortedByMidiNum = listNotesOctave4.sortedBy { it.midiNumber }
    println("Список, отсортированный по миди: $sortedByMidiNum")

}
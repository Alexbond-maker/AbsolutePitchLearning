package com.alexander.chapter09.exercise02

import com.alexander.chapter04.exercise01.Note
import com.alexander.chapter04.exercise01.NoteName
import com.alexander.chapter04.exercise01.Octave
import java.util.Map.entry

val notes: List<Note> = listOf(
    Note(NoteName.C, Octave.ONE_LINE_OCTAVE),
    Note(NoteName.C_SHARP, Octave.ONE_LINE_OCTAVE),
    Note(NoteName.D, Octave.ONE_LINE_OCTAVE),
    Note(NoteName.D_SHARP, Octave.ONE_LINE_OCTAVE),
    Note(NoteName.E, Octave.ONE_LINE_OCTAVE),
    Note(NoteName.F, Octave.ONE_LINE_OCTAVE),
    Note(NoteName.F_SHARP, Octave.ONE_LINE_OCTAVE),
    Note(NoteName.G, Octave.ONE_LINE_OCTAVE),
    Note(NoteName.G_SHARP, Octave.ONE_LINE_OCTAVE),
    Note(NoteName.A, Octave.ONE_LINE_OCTAVE),
    Note(NoteName.A_SHARP, Octave.ONE_LINE_OCTAVE),
    Note(NoteName.B, Octave.ONE_LINE_OCTAVE)
)

val mixedOctaves: List<Note> = listOf(
    Note(NoteName.C, Octave.ONE_LINE_OCTAVE),      // C4
    Note(NoteName.D, Octave.ONE_LINE_OCTAVE),      // D4
    Note(NoteName.C, Octave.TWO_LINE_OCTAVE),      // C5
    Note(NoteName.E, Octave.ONE_LINE_OCTAVE),      // E4
    Note(NoteName.D, Octave.TWO_LINE_OCTAVE),      // D5
    Note(NoteName.C, Octave.GREAT_OCTAVE),         // C2
)

val manyC: List<Note> = listOf(
    Note(NoteName.C, Octave.GREAT_OCTAVE),       // C2
    Note(NoteName.C, Octave.SMALL_OCTAVE),       // C3
    Note(NoteName.C, Octave.ONE_LINE_OCTAVE),    // C4
    Note(NoteName.C, Octave.TWO_LINE_OCTAVE),    // C5
    Note(NoteName.D, Octave.ONE_LINE_OCTAVE),    // D4
    Note(NoteName.E, Octave.ONE_LINE_OCTAVE),    // E4
    Note(NoteName.C, Octave.THREE_LINE_OCTAVE),  // C6
)

fun runCollectionsExercise14() {
    // Часть 1. Разделить ноты на белые и чёрные
    val notesByKeyColor = notes.groupBy { it.name.isBlack }
    println("Ноты, имеющие чёрные клавиши: ${notesByKeyColor[true]}")
    println("Ноты, имеющие белые клавиши: ${notesByKeyColor[false]}")
    println("Количество чёрных: ${notesByKeyColor[true]?.size}")
    println("Количество белых: ${notesByKeyColor[false]?.size}")

    // Часть 2. Сгруппировать по октаве
    val notesByOctaves = mixedOctaves.groupBy { it.octave }
    println(notesByOctaves[Octave.ONE_LINE_OCTAVE])
    println(notesByOctaves[Octave.TWO_LINE_OCTAVE])
    println(notesByOctaves[Octave.GREAT_OCTAVE])

    // Дополнительно: пройдись по словарю циклом и выведи каждую октаву со списком нот:
    notesByOctaves.forEach {
        println("Ноты, принадлежащие октаве ${it.key}: ${it.value}")
    }
    // Часть 3. Группировка по имени ноты
    val notesByName = manyC.groupBy { it.name }

    for ((name, notes) in notesByName) {
        println("Ноты $name: $notes")
    }
    notesByName.forEach {
        println("Ноты ${it.key}: ${it.value}")
    }

    // Часть 4. groupBy + mapValues — количество в каждой группе
    val noteCountByName = manyC.groupBy { it.name }
        // value - список нот, имеющих одинаковое имя
        .mapValues { it.value.size }
    println(noteCountByName)

    // Проверь на notes из Части 1: notesByKeyColor
    val noteCountByKeyColor = notesByKeyColor.mapValues { it.value.size }
    println(noteCountByKeyColor)

    // Часть 5. groupBy + mapValues + обработка значений
    //Собери для каждой октавы из Части 2 строку вида "C4, D4, E4":
    // Подсказка: в mapValues лямбда получает Map.Entry<K, List<V>>.
    // Можно деструктурировать: { (_, noteList) -> ... } — _ для ключа, noteList для значения.
    val noteStringsByOctave = mixedOctaves.groupBy { it.octave }
        .mapValues { (_, noteList) -> noteList.joinToString(", ") }
    println(noteStringsByOctave)
    // Способ 2
    val noteStringsByOctaveFold = mixedOctaves.groupingBy { it.octave }
        .fold("") { acc, note ->
            if (acc.isEmpty()) "$note" else "$acc, $note"
        }
    println(noteStringsByOctaveFold)
    println("====================================================================")
    // Часть 6. eachCount() — самый короткий способ
    // часть 4. через eachCount
    val noteCountByNameWithEachCount = manyC.groupingBy { it.name }.eachCount()
    println(noteCountByNameWithEachCount)

    // Часть 7. groupBy + сортировка результата
    //отсортируй группы по количеству нот (по убыванию): [(C, 5), (D, 1), (E, 1)]
    val notesSortedByCount = manyC.groupingBy { it.name }
        .eachCount()
        .entries
        .sortedByDescending { it.value }
        .map { it.key to it.value }
    println(notesSortedByCount)
    println("================================================")
    println(emptyList<Int>().groupBy { it % 2 })   // ?
}
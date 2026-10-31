package com.alexander.chapter10.exercise01
import com.alexander.chapter04.exercise01.Note
import com.alexander.chapter04.exercise01.NoteName
import com.alexander.chapter04.exercise01.Octave

// Логика: очистить строку (trim, uppercase), проверить длину, взять последний символ как октаву, остальное как имя ноты.
// Если не получается — вернуть null. (Можешь скопировать логику из Conversion.kt, которую ты писал ранее).
fun String.toNoteRegex(): Note? {
    val cleanedString = this.trim().uppercase()
    val regex = """(?<name>[A-G]#?)(?<octave>[0-8])""".toRegex()
    val matchResult = regex.matchEntire(cleanedString)
    if (matchResult != null) {
        val displayName = matchResult.groups["name"]?.value ?: return null
        val octaveNumber = matchResult.groups["octave"]?.value?.toIntOrNull() ?: return null
        val name = NoteName.findByDisplayName(displayName) ?: return null
        val octave = Octave.fromNumber(octaveNumber) ?: return null
        return Note(name, octave)
    }
    return null
}

fun runExtensionExerciseToNoteRegex01(){
    val note = "c4".toNoteRegex()
    println(note)

}

fun String.parse(){
    // 1. Быстро убираем пробелы по краям, находя реальные границы текста
    var start = 0
    var end = this.length - 1
    while (start <= end && this[start] <= ' ') start++
    while (end >= start && this[end] <= ' ') end--

    // Валидная нота может быть длиной только от 2 (например, "C4") до 3 символов ("C#4")
}
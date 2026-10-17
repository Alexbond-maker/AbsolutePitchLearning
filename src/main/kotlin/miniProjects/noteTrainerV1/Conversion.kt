package com.alexander.miniProjects.noteTrainerV1

import com.alexander.chapter04.exercise01.Note
import com.alexander.chapter04.exercise01.NoteName
import com.alexander.chapter04.exercise01.Octave

object Conversion{
    fun stringToNote(value: String): Note? {
        // Регулярное выражение:
        // (?<name>[A-G]#?) — группа "name": буква от A до G, за которой может идти #
        // (?<octave>) — группа "octave":
        val regex = """(?<name>[A-G]#?)(?<octave>[0-8])""".toRegex()
        val matchResult = regex.matchEntire(value)
        if(matchResult != null) {
            val displayName = matchResult.groups["name"]?.value ?: return null
            val octaveNum = matchResult.groups["octave"]?.value?.toIntOrNull() ?: return null
            val octave = Octave.octaveFromNumber(octaveNum) ?: return null
            val noteName = NoteName.findByDisplayName(displayName) ?: return null
            return Note(noteName, octave)
        }
        return null
    }
}
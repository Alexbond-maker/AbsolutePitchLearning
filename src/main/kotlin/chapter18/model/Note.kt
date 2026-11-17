package com.alexander.chapter18.model

import com.alexander.chapter18.input.InvalidNoteException

private fun midiNumberOf(name: NoteName, octave: Octave): Int =
    (octave.number + 1) * 12 + name.semitone

data class Note(val name: NoteName, val octave: Octave) {
    val midiNumber: Int = midiNumberOf(name, octave)

    companion object {

        fun fromMidiNumber(midiNumber: Int): Note? {
            if(midiNumber !in 12..127) return null
            val semitone = midiNumber%12
            val octave = Octave.fromNumber(midiNumber / 12 - 1) ?: return null
            val name = when(semitone) {
                0 -> NoteName.C
                1 -> NoteName.C_SHARP
                2 -> NoteName.D
                3 -> NoteName.D_SHARP
                4 -> NoteName.E
                5 -> NoteName.F
                6 -> NoteName.F_SHARP
                7 -> NoteName.G
                8 -> NoteName.G_SHARP
                9 -> NoteName.A
                10 -> NoteName.A_SHARP
                11 -> NoteName.B
                else -> return null
            }
            return Note(name, octave)
        }
        fun of(name: NoteName, octave: Octave): Note {
            if(midiNumberOf(name, octave) !in 12..127) throw InvalidNoteException("Ошибка создания ноты. midiNumber вне диапазона 12..127")
            return Note(name, octave)
        }
    }

    override fun toString(): String{
        return "${name.displayName}${octave.number}"
    }
}
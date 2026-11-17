package com.alexander.chapter18.model

import com.alexander.chapter18.input.InvalidNoteException

enum class NoteName(val semitone: Int, val displayName: String, val isBlack: Boolean) {
    C(0, "C", false),
    C_SHARP(1, "C#", true),
    D(2, "D", false),
    D_SHARP(3, "D#", true),
    E(4, "E", false),
    F(5, "F", false),
    F_SHARP(6, "F#", true),
    G(7, "G", false),
    G_SHARP(8, "G#", true),
    A(9, "A",false),
    A_SHARP(10, "A#", true),
    B(11, "B", false),;

    companion object {
        fun findByDisplayName(name: String): NoteName = when(name.uppercase()){
            "C" -> NoteName.C
            "C#" -> NoteName.C_SHARP
            "D" -> NoteName.D
            "D#" -> NoteName.D_SHARP
            "E" -> NoteName.E
            "F" -> NoteName.F
            "F#" -> NoteName.F_SHARP
            "G" -> NoteName.G
            "G#" -> NoteName.G_SHARP
            "A" -> NoteName.A
            "A#" -> NoteName.A_SHARP
            "B" -> NoteName.B
            else -> throw InvalidNoteException("Ноты с названием $name не существует.")
        }
    }

}
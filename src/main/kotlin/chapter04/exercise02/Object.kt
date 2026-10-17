package com.alexander.chapter04.exercise02

import com.alexander.chapter04.exercise01.NoteName
import kotlin.math.pow

object MusicTheory {
    // 1. Константа: частота ноты A4
    val A4_FREQUENCY = 440.0

    // 2. Функция: полутон по имени ноты (это та самая semitoneOf из упр. 4)
    fun semitoneOf(name: String): Int? {
        return NoteName.findByDisplayName(name)?.semitone
    }

    // 3. Функция: имя ноты по полутону (обратная операция)
    fun nameBySemitone(semitone: Int): String? = when (semitone) {
        0 -> NoteName.C.displayName
        1 -> NoteName.C_SHARP.displayName
        2 -> NoteName.D.displayName
        3 -> NoteName.D_SHARP.displayName
        4 -> NoteName.E.displayName
        5 -> NoteName.F.displayName
        6 -> NoteName.F_SHARP.displayName
        7 -> NoteName.G.displayName
        8 -> NoteName.G_SHARP.displayName
        9 -> NoteName.A.displayName
        10 -> NoteName.A_SHARP.displayName
        11 -> NoteName.B.displayName
        else -> return null
    }

    // 4. Функция: частота ноты по её MIDI-номеру
    // Подсказка: A4 = MIDI 69 = 440 Гц. Формула:
    // frequency = 440 * 2^((midi - 69) / 12.0)
    fun frequencyOf(midiNumber: Int): Double {
        return A4_FREQUENCY * 2.0.pow((midiNumber - 69) / 12.0)
    }
}
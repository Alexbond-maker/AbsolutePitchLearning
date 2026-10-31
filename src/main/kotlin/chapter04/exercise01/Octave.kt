package com.alexander.chapter04.exercise01

enum class Octave(val number: Int) {
    SUB_CONTRA_OCTAVE(0),
    CONTRA_OCTAVE(1),
    GREAT_OCTAVE(2),
    SMALL_OCTAVE(3),
    ONE_LINE_OCTAVE(4),
    TWO_LINE_OCTAVE(5),
    THREE_LINE_OCTAVE(6),
    FOUR_LINE_OCTAVE(7),
    FIVE_LINE_OCTAVE(8),
    SIX_LINE_OCTAVE(9);

    companion object {
        fun fromNumber(number: Int): Octave? = when(number) {
            0 -> Octave.SUB_CONTRA_OCTAVE
            1 -> Octave.CONTRA_OCTAVE
            2 -> Octave.GREAT_OCTAVE
            3 -> Octave.SMALL_OCTAVE
            4 -> Octave.ONE_LINE_OCTAVE
            5 -> Octave.TWO_LINE_OCTAVE
            6 -> Octave.THREE_LINE_OCTAVE
            7 -> Octave.FOUR_LINE_OCTAVE
            8 -> Octave.FIVE_LINE_OCTAVE
            9 -> Octave.SIX_LINE_OCTAVE
            else -> null
        }
    }
}
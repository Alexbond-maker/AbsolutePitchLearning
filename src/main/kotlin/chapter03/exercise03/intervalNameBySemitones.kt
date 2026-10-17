package com.alexander.chapter03.exercise03

import kotlin.math.abs

enum class IntervalName(val semitone: Int, val displayName: String){
    PERFECT_PRIME(0, "чистая прима"),
    MINOR_SECOND(1, "малая секунда"),
    MAJOR_SECOND(2, "большая секунда"),
    MINOR_THIRD(3, "малая терция"),
    MAJOR_THIRD(4, "большая терция"),
    PERFECT_FOURTH(5, "чистая кварта"),
    TRITONE(6, "тритон"),
    PERFECT_FIFTH(7, "чистая квинта"),
    MINOR_SIXTH(8, "малая секста"),
    MAJOR_SIXTH(9, "большая секста"),
    MINOR_SEVENTH(10, "малая септима"),
    MAJOR_SEVENTH(11, "большая септима"),
    PERFECT_OCTAVE(12, "чистая октава");

    companion object {
        fun fromSemitones(semitone: Int): IntervalName? {
            val n = abs(semitone);
            return when (n) {
                0 -> IntervalName.PERFECT_PRIME
                1 -> IntervalName.MINOR_SECOND
                2 -> IntervalName.MAJOR_SECOND
                3 -> IntervalName.MINOR_THIRD
                4 -> IntervalName.MAJOR_THIRD
                5 -> IntervalName.PERFECT_FOURTH
                6 -> IntervalName.TRITONE
                7 -> IntervalName.PERFECT_FIFTH
                8 -> IntervalName.MINOR_SIXTH
                9 -> IntervalName.MAJOR_SIXTH
                10 -> IntervalName.MINOR_SEVENTH
                11 -> IntervalName.MAJOR_SEVENTH
                12 -> IntervalName.PERFECT_OCTAVE
                else -> null
            }
        }
    }
}



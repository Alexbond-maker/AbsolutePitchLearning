package com.alexander.chapter05.exersice4

enum class ChordType(
    val firstInterval: Int,
    val secondInterval: Int,
    val displayName: String
){
    MINOR(3, 4, "минор"),
    MAJOR(4, 3, "мажор");

    companion object {
        fun fromIntervals(first: Int, second: Int): ChordType? = when {
            first == 3 && second == 4 -> MINOR
            first == 4 && second == 3 -> MAJOR
            else -> null
        }
    }
}
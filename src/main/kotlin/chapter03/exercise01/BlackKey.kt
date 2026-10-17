package com.alexander.chapter03.exercise01

fun isBlackKey(noteName: String): Boolean = when(noteName.uppercase()){
        "C#", "D#" ,"F#", "G#", "A#" -> true
        else -> false
    }

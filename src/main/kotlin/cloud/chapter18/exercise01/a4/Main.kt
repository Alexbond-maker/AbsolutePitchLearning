package com.alexander.cloud.chapter18.exercise01.a4

open class Sound
data class Note(val name: String) : Sound()
data class Interval(val semitones: Int) : Sound()
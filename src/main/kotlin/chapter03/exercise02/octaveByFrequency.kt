package com.alexander.chapter03.exercise02

// Октава по частоте — функция принимает частоту звука в герцах и возвращает номер октавы.
fun octaveByFrequency(frequency: Double): Int = when (frequency) {
        in 16.35 ..< 32.70 -> 0
        in 32.70 ..< 65.41 -> 1
        in 65.41 ..< 130.81 -> 2
        in 130.81 ..< 261.63 -> 3
        in 261.63 ..< 523.25 -> 4
        in 523.25 ..< 1046.50 -> 5
        in 1046.50 ..< 2093.00 -> 6
        in 2093.00 ..< 4186.01 -> 7
        else -> -1
    }


package com.alexander.chapter11.exercise03

import com.alexander.chapter10.exercise01.toNote


fun String?.parseAndDescribe(){
    val message = this?.let{
        val note = this.toNote()
        note?.let{
            "Вы ввели: $it, её MIDI-номер: ${it.midiNumber}"
        } ?: "Некорректный ввод"
    } ?: "Передан null"
    println(message)
}
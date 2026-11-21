package com.alexander.cloud.chapter19.exercise03.step4

class Банка<in Т> {
    private val содержимое = mutableListOf<Т>()

    fun положить(вещь: Т) {
        содержимое.add(вещь)
    }

    /*fun достать(): Т = содержимое.last() Параметр типа Т объявлен с модификатором in,
    но используется в позиции out (в типе Т класса Банка<in Т>).*/
}
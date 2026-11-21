package com.alexander.cloud.chapter19.test.step3.exerciseA

import com.alexander.cloud.chapter19.test.step3.Фрукт
import com.alexander.cloud.chapter19.test.step3.Яблоко
import com.alexander.cloud.chapter19.test.step3.Груша

class Банка<out Т : Фрукт>(private val содержимое: Т) { // out допустим, потому что Т только выходит наружу (val + функция достать)
    fun достать(): Т = содержимое                       // и функция только выдаёт Т наружу
}

fun показать(банка: Банка<Фрукт>) { // здесь ярлычок с типом Банка<Фрукт> может безопасно работать и с типом
                                    // Банка<Яблоко> и с типом Банка<Груша>, потому что и Яблоко и Груша являются Фруктами
    println(банка.достать())
}

fun main() {
    показать(Банка(Яблоко()))
    показать(Банка(Груша()))
    val банкаЯблок: Банка<Яблоко> = Банка(Яблоко())
    показать(банкаЯблок)
}
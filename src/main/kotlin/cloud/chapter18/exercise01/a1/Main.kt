/*A1. Один параметр типа

Напишите класс Box<T> с одним свойством val content: T. Создайте три коробки: с числом, со строкой и с Note("A").
Не указывайте тип явно (Box(5), а не Box<Int>(5)) и посмотрите в IDE, какой тип вывел компилятор.
Пришлите, что вы увидели.*/
package com.alexander.cloud.chapter18.exercise01.a1

open class Sound
data class Note(val name: String) : Sound()
data class Interval(val semitones: Int) : Sound()

class Box<T>(val content: T)

fun main() {
    // Компилируется, потому что T выводится как String
    val boxString = Box("Привет!") // Box<String>
    // Компилируется, потому что T выводится как Int
    val boxInt = Box(5) // Box<Int>
    // Компилируется, потому что T выводится как Note
    val boxNote = Box(Note("A")) // Box<Note>
}
/*A2. Два параметра типа

Напишите class Duo<A, B>(val first: A, val second: B). Создайте Duo с Note и Interval, затем с String и Int.
Потом ответьте: чем это отличается от двух отдельных классов NoteAndInterval и StringAndInt?*/
package com.alexander.cloud.chapter18.exercise01.a2
open class Sound
data class Note(val name: String) : Sound()
data class Interval(val semitones: Int) : Sound()

class Duo<A, B>(val first: A, val second: B) // Ничем не отличается от двух отдельных классов

class NoteAndInterval(val note: Note, val interval: Interval)
class IntAndString(val num: Int, val string: String)

fun main(){
    val noteAndInterval = Duo<Note, Interval>(Note("A"), Interval(10))
    val intAndString = Duo<Int, String>(5, "Отлично")
}


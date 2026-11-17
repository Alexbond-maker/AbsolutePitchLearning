package com.alexander.cloud.chapter18.exercise01.a3

//A3. Ограничение и неожиданность
open class Sound
data class Note(val name: String) : Sound()
data class Interval(val semitones: Int) : Sound()

class Exercise<T : Sound>(val question: T, val answer: T) {
    fun isCorrect(): Boolean = question == answer
}

fun main(){
    //Сначала предскажите без запуска, что произойдёт с каждой строкой:

    val e1 = Exercise(Note("A"), Note("A"))  //скомпилируется, потому что вместо T подставится Note.
    val e2 = Exercise(Note("A"), Note("B")) //Скомпилируется, потому что вместо T подставится Note

// val e4 = Exercise("A", "A")     // Не скомпилируется. T имеет ограничение Sound. String не явл. подклассом Sound.
    val note = Note("A")
    val interval = Interval(7)
    val e3 = Exercise(note, interval)   // наведите курсор на e3 (e3: Exercise<Sound>)
    val e5 = Exercise(note, interval)
}

/*Потом проверьте и сравните с прогнозом. Подсказка для e3: подумайте, какой T подошёл бы одновременно к Note и к Interval.
Это пример того, как «лишнее» разрешение компилятора может скрыть вашу логическую ошибку. К этому вернёмся в блоке C.*/

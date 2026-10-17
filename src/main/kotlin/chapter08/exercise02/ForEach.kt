package com.alexander.chapter08.exercise02

/*
🎯 Упражнение 8.2. forEach и индексы
Файл: chapter08/exercise02/ForEach.kt

Задание:

kotlin
val notes = listOf("C", "D", "E", "F", "G", "A", "B")
1. Через forEach выведите каждую ноту на новой строке.

2. Через forEachIndexed выведите: "1: C", "2: D", ..., "7: B".
Подсказка: forEachIndexed { index, note -> ... }. Индекс начинается с 0, поэтому к нему надо прибавить 1.

3. Получите первый элемент через notes[0] и последний через notes[notes.size - 1].

4. Попробуйте notes[10]. Что произойдёт? Запишите — это важно.

5. Попробуйте notes.getOrNull(10). Что вернёт?

6. Попробуйте notes.first() и notes.last(). Что это за функции?
Чем отличаются от notes[0] и notes[notes.size - 1]?

Проверьте:

kotlin
notes[0]            // "C"
notes[6]            // "B"
notes[10]           // ← ОШИБКА
notes.getOrNull(10) // null
notes.first()       // "C"
notes.last()        // "B"
Вопрос для размышления. В чём разница между notes[10] и notes.getOrNull(10)? Когда какой использовать?*/

fun runCollectionsExercise02() {
    val notes = listOf<String>("C", "D", "E", "F", "G", "A", "B")
    notes.forEach{ println(it) }
    notes.forEachIndexed { index, string ->  print("\"${index+1}: $string\" ") }
    println()
    println("1-й элемент notes: ${notes[0]}")
    println("Последний элемент notes: ${notes[notes.size - 1]}")
    //println(notes[10]) Index is always out of bounds падение программы
    println(notes.getOrNull(10)) // возвращает null
    println("Первый элемент notes: ${notes.first()}")
    println("Последний элемент notes: ${notes.last()}")

    val emptyList = listOf<String>()
    println(emptyList.firstOrNull())
    println(emptyList.getOrNull(0))
    //println(emptyList[0])
}
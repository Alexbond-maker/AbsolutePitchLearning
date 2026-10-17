package com.alexander.chapter08.exercise03

/*
🎯 Упражнение 8.3. map — «в хвост и в гриву»
Файл: chapter08/exercise03/MapOperation.kt

Дано: val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

10 примеров:

Удвойте → [2, 4, 6, ..., 20].

Возведите в квадрат → [1, 4, 9, ..., 100].

Преобразуйте в строку с префиксом: "num: 1".

Проверьте чётность (it % 2 == 0).

Прибавьте 100.

Преобразуйте в отрицательные.

Строка из N символов: "X".repeat(it).

Первая цифра: it.toString().first().digitToInt().

Список из двух элементов: listOf(it, it * 2).

Пара: it to it * it.

Оберните в runCollectionsExercise03() и вызовите из Main.kt.*/

fun runCollectionsExercise03(){
    val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    val doubleNumbers = numbers.map{ it * 2 }   //Удвоение → [2, 4, 6, ..., 20].
    println(doubleNumbers)
    val squaresOfNumbers = numbers.map{ it * it }  // Возведение в квадрат → [1, 4, 9, ..., 100].
    println(squaresOfNumbers)
    val transformedNumbers = numbers.map{"num: $it"} // Преобразование в строку с префиксом: "num: 1".
    println(transformedNumbers)
    val parityCheck = numbers.map{ it % 2 == 0 } // Проверка чётности (it % 2 == 0).
    println(parityCheck)
    val evenNumbers = numbers.filter{it % 2 == 0}
    println(evenNumbers)
    val add100 = numbers.map{it + 100}  //Прибавляем 100.
    println(add100)
    val negativeNums = numbers.map{it * -1} // Преобразование в отрицательные.
    println(negativeNums)
    val strX = numbers.map{"X".repeat(it)}  // Строка из N символов: "X".repeat(it).
    println(strX)
    val firstNum = numbers.map{ it.toString().first().digitToInt()} // Первая цифра: it.toString().first().digitToInt().
    println(firstNum)
    val listToo = numbers.map{listOf(it, it*2)}    // Список из двух элементов: listOf(it, it * 2).
    println(listToo)
    val pair = numbers.map{it to it * it }  // Пара: it to it * it.
    println(pair)
}


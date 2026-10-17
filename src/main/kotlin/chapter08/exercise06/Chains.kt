package com.alexander.chapter08.exercise06

fun runCollectionsExercise06() {
    val numbers = (1..20).toList()
    /*1. Чётные × 10, по убыванию, топ-3.
    Ожидание: [200, 180, 160].*/
    val task1 = numbers.filter { it % 2 == 0 }.map{ it * 10 }.sortedDescending().take(3)
    println(task1)
    /*2. Простые числа, возведённые в квадрат.
    Ожидание: [4, 9, 25, 49, 121, 169, 289, 361].*/
    val task2 = numbers.filter { number ->
        number > 1 &&
                (2..number/2).all { divider -> number % divider != 0 }
    }
        .map{ it * it }
    println(task2)

    /*3. Числа от 5 до 15, умноженные на 3.
    Ожидание: [15, 18, 21, 24, 27, 30, 33, 36, 39, 42, 45].*/
    val task3 = numbers.filter{ it in 5..15}.map{it * 3}
    println(task3)

    /*4. Все числа → строки, отфильтрованные по длине 2.
    Ожидание: ["10", "11", ..., "20"] — 11 строк.*/
    val task4 = numbers.map { it.toString() }
        .filter { it.length == 2 }
    println(task4)

    /*5. Делители 60 (из диапазона 1..20).
    Ожидание: [1, 2, 3, 4, 5, 6, 10, 12, 15, 20].*/
    val task5 = numbers.filter { 60 % it == 0}
    println(task5)
    /*6. Пять самых больших чисел, возведённых в квадрат.
    Ожидание: [400, 361, 324, 289, 256].*/
    val task6 = numbers.sortedDescending().take(5).map { it * it }
    println(task6)

}
package com.alexander.chapter08.exercise04

/*
🎯 Упражнение 8.4. filter — «в хвост и в гриву»
Файл: chapter08/exercise04/FilterOperation.kt

Дано: val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

8 примеров:

Чётные → [2, 4, 6, 8, 10].

Нечётные → [1, 3, 5, 7, 9].

Больше 5 → [6, 7, 8, 9, 10].

В диапазоне 3..7 → [3, 4, 5, 6, 7].

Делители 12 (числа, на которые 12 делится без остатка, среди наших чисел):
12 % it == 0 → [1, 2, 3, 4, 6] (12 не войдёт — его нет в списке).

Простые числа → [2, 3, 5, 7]. Подсказка: проверка — «нет делителей от 2 до it/2».

Не простые — противоположное.

Кратные 3 или 5 → [3, 5, 6, 9, 10].

Оберните в runCollectionsExercise04() и вызовите из Main.kt.*/

fun runCollectionsExercise04(){
    val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    val even = numbers.filter{ it % 2 == 0}// Чётные → [2, 4, 6, 8, 10].
    println(even)
    val odd = numbers.filter{ it % 2 > 0}// Нечётные → [1, 3, 5, 7, 9].
    println(odd)
    val moreThenFive = numbers.filter{ it > 5 }// Больше 5 → [6, 7, 8, 9, 10].
    println(moreThenFive)
    val range = numbers.filter{ it in 3..7}// В диапазоне 3..7 → [3, 4, 5, 6, 7].
    println(range)
    val divisors12 = numbers.filter{ 12 % it == 0}// Делители 12
    println(divisors12)
    val primeNumbers = numbers.filter { number ->
        number > 1
        &&  (2..number/2).all {divider -> (number % divider) != 0}}
        // Простые числа → [2, 3, 5, 7].
    println(primeNumbers)
    // Не простые — противоположное.
    val notPrimeNumbers = numbers.filterNot{number ->
        number > 1 &&
        (2..number/2).all {divider -> (number % divider) != 0}}
    println(notPrimeNumbers)
    // Кратные 3 или 5 → [3, 5, 6, 9, 10].
    val multiplesOfThreeOrFive = numbers.filter{ it % 3 == 0 || it % 5 == 0}
    println(multiplesOfThreeOrFive)

    val nums = listOf(1, 2, 3)
    println(nums.filter{ it > 100}) // пустой список
    println(nums.filter{ it > 0})
}
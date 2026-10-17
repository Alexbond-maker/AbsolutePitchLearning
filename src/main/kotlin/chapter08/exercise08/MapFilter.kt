package com.alexander.chapter08.exercise08

fun runCollectionsExercise08(){
    val numbers = (1..30).toList()
    // Чётные → утроенные. Ожидание: [6, 12, 18, 24, 30, 36, 42, 48, 54, 60, 66, 72, 78, 84, 90].
    val evenByThree = numbers.filter { it % 2 == 0 }. map { it * 3 }
    println(evenByThree)

    // Кратные 3 → в квадрат. Ожидание: [9, 36, 81, 144, ...].
    val multiplesOf3 = numbers.filter { it % 3 == 0 }.map { it * it }
    println(multiplesOf3)

    // Простые → +100. Ожидание: [102, 103, 105, 107, 111, 113, 117, 119, 123, 127, 129].
    val primeAdd100 = numbers.filter { number ->
        number > 1 &&
                (2..number / 2).all { divider ->
                    number % divider != 0
                }
    }
        .map { it + 100 }
    println(primeAdd100)

    // Не кратные 2 и 3 → строки с префиксом "n=". Ожидание: ["n=1", "n=5", "n=7", "n=11", ...].
    val notMultiplesOfTwoAndThree = numbers.filterNot { it % 2 == 0 || it % 3 == 0 }
        .map { "n = $it" }
    println(notMultiplesOfTwoAndThree)

    /*В диапазоне 10..20 → делённые на 2.
    Ожидание: [5, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10] — потому что 10/2=5, 11/2=5, 12/2=6, ... целочисленное деление!
    Обратите внимание — тут нечётные числа дают то же значение, что и предыдущее чётное.*/
    val dividedByTwo = numbers.filter { it in 10..20}.map { it / 2 }
    println(dividedByTwo)

    // filter чётные, map × 2. Результат?
    val doubledEvenNumbers1 = numbers.filter { it % 2 == 0 }.map { it * 2 }
    // Здесь сначала были выбраны все чётные числа из диапазона 1..60, их получилось 15,
    // а потом только они были умножены на 2
    println(doubledEvenNumbers1) // [4, 8, 12, 16, 20, 24, 28, 32, 36, 40, 44, 48, 52, 56, 60]

    // map × 2, filter чётные. Результат?
    val doubledEvenNumbers2 = numbers.map { it * 2 }.filter { it % 2 == 0}
    // Здесь после * 2 все числа в диапазоне стали чётными. Их получилось 30
    println(doubledEvenNumbers2) // [2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32, 34, 36, 38, 40, 42, 44, 46, 48, 50, 52, 54, 56, 58, 60]
}
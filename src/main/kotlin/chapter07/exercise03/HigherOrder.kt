package com.alexander.chapter07.exercise03

import com.alexander.chapter07.exercise02.double

fun transformAllV1(numbers: List<Int>, op: (Int) -> Int): List<Int> {
    var list: List<Int> = emptyList()
    for (num in numbers) {
        list += op(num)
    }
    return list
}

fun transformAllV2(numbers: List<Int>, op: (Int) -> Int): List<Int> {
    val mList = mutableListOf<Int>()
    for (num in numbers) {
        mList.add(op(num))
    }
    return mList
}

fun multiplier(factor: Int): (Int) -> Int {
    return { i -> i * factor }
}

fun compose(f: (Int) -> Int, g: (Int) -> Int): (Int) -> Int {
    return { x -> g(f(x)) }
}

fun runHigherOrderExercises(){
    /*println(transformAllV1(listOf(1, 2, 3), ::double))
    println(transformAllV1(listOf(1, 2, 3)) {it * it})
    println(transformAllV1(listOf(1, 2, 3)) {it + 100})

    println(transformAllV2(listOf(1, 2, 3), ::double))
    println(transformAllV2(listOf(1, 2, 3)) { it * it })
    println(transformAllV2(listOf(1, 2, 3)) {it + 100 })*/

    val bigList = (0..100000).toList()
    val start1 = System.currentTimeMillis()
    transformAllV1(bigList, ::double)
    val time1 = System.currentTimeMillis() - start1

    val start2 = System.currentTimeMillis()
    transformAllV2(bigList, ::double)
    val time2 = System.currentTimeMillis() - start2

    println("Time1: $time1 - Time2: $time2")

    /*val triple = multiplier(3)
    println(triple(5))              // 15
    println(multiplier(10)(3))      // 30

    val addOneThenDouble = compose({it + 1}, ::double)
    println(addOneThenDouble(5))

    val squareThenAdd = compose({it * it }, {it + 10})
    println(squareThenAdd(4))

    // 🎯 Часть 4. Применить compose к transformAll
    val transform = compose({it + 1}, ::double)
    println(transformAllV2(listOf(1, 2, 3), transform))*/
}
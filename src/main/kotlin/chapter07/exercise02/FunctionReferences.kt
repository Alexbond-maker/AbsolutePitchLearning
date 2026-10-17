package com.alexander.chapter07.exercise02

fun runFunctionReferenceExercises(){

    val refA: (Int) -> Int = ::double
    val refB = {x: Int -> x * 2 }
    val refC: (Int) -> Int = { it * 2 }

    println(refA(5))
    println(refB(5))
    println(refC(5))


    println(applyOperation(10, ::double))
    println(applyOperation(10, {x: Int -> x +100}))
    println(applyOperation(10) {it * 100})
}
fun applyOperation(value: Int, op: (Int) -> Int): Int = op(value)
fun double(x: Int): Int = x * 2
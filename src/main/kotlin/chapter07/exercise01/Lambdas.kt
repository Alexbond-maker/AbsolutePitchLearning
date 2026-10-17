package com.alexander.chapter07.exercise01

fun runLambdaExercises(){
    val sum = {args1: Int, args2: Int -> args1 + args2}
    println(sum(1, 2))

    val square: (Int) -> Int = { it * it }
    println(square(3))

    val greet: (String) -> String = { "Привет, $it!" }
    println(greet("Александр"))

    val noArgs: () -> String = { "Привет мир!" }
    println(noArgs())
}


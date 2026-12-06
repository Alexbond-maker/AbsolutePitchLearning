package com.alexander.chapter20.listings
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.yield

fun main() {
    runBlocking {
        launch {
            println("Молот: удар сбоку!")
            tagOut()
            println("Молот: переворот!")
            tagOut()
        }
        println("Каток: бросок с прогибом!")
        tagOut()
        println("Каток: захват четвёркой!")
        tagOut()
        println("Каток: удержание с отсчетом до трех!")
    }
}

suspend fun tagOut() {
    println("  Выход из борьбы!  ")
    yield()
}
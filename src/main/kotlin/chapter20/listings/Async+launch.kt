package com.alexander.chapter20.listings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.launch
import kotlinx.coroutines.async
import kotlinx.coroutines.delay

fun main(args: Array<String>) {
    runBlocking {
        val windows = async(Dispatchers.IO) { order(Product.WINDOWS) }
        val doors = async(Dispatchers.IO) { order(Product.DOORS) }
        launch(Dispatchers.Default) {
            perform("уложить кирпичи")
            launch { perform("установить ${windows.await().description}") }
            launch { perform("установить ${doors.await().description}") }
        }
    }
}

suspend fun order(item: Product): Product{
    println("ЗАКАЗ В ПУТИ >>> ${item.description} уже на подходе!")
    delay(item.deliveryTime)
    println("ЗАКАЗ ДОСТАВЛЕН >>> Ваши ${item.description} прибыли.")
    return item
}

fun perform(taskName: String){
    println("НАЧИНАЕТСЯ ЗАДАНИЕ $taskName")
    Thread.sleep(1_000)
    println("ЗАКОНЧЕНО ЗАДАНИЕ $taskName")
}
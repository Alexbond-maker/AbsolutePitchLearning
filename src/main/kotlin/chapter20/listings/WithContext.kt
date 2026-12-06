package com.alexander.chapter20.listings

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

fun main(){
    runBlocking {
        val bricksJob = launch (Dispatchers.Default) {
            perform("Уложить кирпичи.")
        }
        launch (Dispatchers.IO) {
            val window = order(Product.WINDOWS)
            bricksJob.join()
            withContext(Dispatchers.Default) {
                perform("Установить ${window.description}")
            }
        }
        launch (Dispatchers.IO) {
            val door = order(Product.DOORS)
            bricksJob.join()
            withContext(Dispatchers.Default) {
                perform("Установить ${door.description}")
            }
        }
    }
}
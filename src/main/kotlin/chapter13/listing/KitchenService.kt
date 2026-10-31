package com.alexander.chapter13.listing

interface KitchenService {

    fun prepareEntree(name: String): Entree?    // приготовить основное блюдо
    fun prepareAppetizer(name: String): Appetizer?  //  приготовить закуску
    fun prepareDessert(name: String): Dessert?  // приготовить десерт
    fun receiveCompliment(message: String)  // получить комплимент
}
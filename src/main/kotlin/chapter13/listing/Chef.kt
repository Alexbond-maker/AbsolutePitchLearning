package com.alexander.chapter13.listing

class Shef : KitchenService {

    override fun prepareEntree(name: String): Entree? = when(name){
        "Овощной салат" -> Entree.TOSSED_SALAD
        "Лосось с рисом" -> Entree.SALMON_ON_RICE
        else -> null
    }
    override fun prepareAppetizer(name: String): Appetizer? = when(name){
        "Брускетта" -> Appetizer.BRUSCHETTA
        "Спринг-роллы" -> Appetizer.SPRING_ROLLS
        else -> null
    }
    override fun prepareDessert(name: String): Dessert? = when(name){
        "Чизкейк" -> Dessert.CHEESECAKE
        "Тирамису" -> Dessert.TIRAMISU
        else -> null
    }

    override fun receiveCompliment(message: String) {
        println("Шеф-повар получил комплимент: $message")
    }
}
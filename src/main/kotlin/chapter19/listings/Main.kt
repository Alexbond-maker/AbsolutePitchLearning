package com.alexander.chapter19.listings

fun main(args: Array<String>) {
    val coffeeMug = Mug(Coffee.LIGHT_ROAST)
    drink(coffeeMug.beverage)

    val teaMug = Mug(Tea.GREEN_TEA)
    drink(teaMug.beverage)
}

fun drink(beverage: Coffee) {
    println("Пьёт $beverage кофе")
}

fun drink(beverage: Tea) {
    println("Пьёт $beverage чай")
}
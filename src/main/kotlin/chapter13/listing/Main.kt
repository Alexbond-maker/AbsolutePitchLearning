package com.alexander.chapter13.listing

fun main(){
    val waiter = Waiter(Shef(), Bartender())
    val beverage = waiter.prepareBeverage("Содовая")
    val entree = waiter.prepareEntree("Лосось с рисом")
    waiter.receiveCompliment("Блюдо из лосося было фантастическим!")
    waiter.receiveCompliment("Напиток из персикового чая был фантастическим!")
    waiter.receiveCompliment("Обслуживание было великолепным!")

    println(beverage)
    println(entree)
}
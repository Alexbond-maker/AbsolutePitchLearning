package com.alexander.chapter13.listing

class Waiter (
    private val shef: Shef,
    private val bartender: Bartender): KitchenService by shef, BarService by bartender {

    fun acceptPayment(money: Int) = println("Спасибо, что заплатили за еду.")
    override fun prepareEntree(name: String): Entree? {
        return if(name == "Овощной салат") Entree.TOSSED_SALAD
        else shef.prepareEntree(name)
    }
    override fun receiveCompliment(message: String) = when  {
        message.contains("блюдо", true) -> shef.receiveCompliment(message)
        message.contains("напиток", true) -> bartender.receiveCompliment(message)
        else -> println("Официант получил комплимент: $message")
    }
    // теперь напитки готовит бармен
    /*override fun prepareBeverage(name: String) = bartender.prepareBeverage(name)*/

    // ... но для приготовления блюда ему нужен шеф-повар
    /*override val specials: List<String> get() = shef.specials

    override fun prepareAppetizer(name: String): Appetizer? = shef.prepareAppetizer(name)
    override fun prepareDessert(name: String) = shef.prepareDessert(name)
    override fun receiveCompliment(message: String) = shef.receiveCompliment(message)*/

}
package com.alexander.chapter13.listing

class Bartender: BarService{
    override fun prepareBeverage(name: String): Beverage? = when(name) {
        "Вода" -> Beverage.WATER
        "Содовая" -> Beverage.SODA
        "Персиковый чай" -> Beverage.PEACH_ICED_TEA
        "Чай-лимонад" -> Beverage.TEA_LEMONADE
        else -> null
    }

    override fun receiveCompliment(message: String) {
        println("Бармен получил комплимент: $message")
    }
}
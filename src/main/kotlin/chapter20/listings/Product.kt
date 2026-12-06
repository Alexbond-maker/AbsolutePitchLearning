package com.alexander.chapter20.listings

enum class Product(val description: String, val deliveryTime: Long) {
    DOORS("Двери", 750),
    WINDOWS("Окна", 1_250)
}
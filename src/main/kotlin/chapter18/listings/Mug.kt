package com.alexander.chapter18.listings

class Mug<T: Beverage>(val beverage: T) {
    val temperature = beverage.idealTemperature
}
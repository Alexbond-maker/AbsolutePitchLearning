package com.alexander.chapter19.listings

class Mug<T: Beverage>(val beverage: T) {
    val temperature = beverage.idealTemperature
}
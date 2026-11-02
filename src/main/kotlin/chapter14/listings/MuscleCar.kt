package com.alexander.chapter14.listings

import chapter14.listings.Car

class MuscleCar(): Car(5.0) {
    override fun makeEngineSound() =
        when{
            speed < 10.0 -> println("Врууум")
            speed < 20.0 -> println("Врууууууууум")
            else -> println("Врууууууууууууууууууууум!")
        }
}
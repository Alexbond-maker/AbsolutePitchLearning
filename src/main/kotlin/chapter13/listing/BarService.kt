package com.alexander.chapter13.listing

interface BarService{
    fun prepareBeverage(name: String): Beverage?
    fun receiveCompliment(message: String)
}
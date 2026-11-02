package com.alexander.chapter14.statistics

class AdvancedStatistics: Statistics() {
    fun calculateAccuracy() = correct * 100.0 / (correct + wrong)
}
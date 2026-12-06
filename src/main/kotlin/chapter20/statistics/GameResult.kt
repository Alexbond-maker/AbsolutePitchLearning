package com.alexander.chapter20.statistics

data class GameResult(val correct: Int, val wrong: Int){
    fun getAccuracy(): Double  {
        val total = correct + wrong
        if(correct > 0) {
            return correct * 100.0 / total
        } else
            return 0.0
    }
}
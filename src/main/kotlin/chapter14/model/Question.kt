package com.alexander.chapter14.model

interface Question : Answerable, Describable {
    override fun describeAnswer(): String = correctAnswer.toString()
}
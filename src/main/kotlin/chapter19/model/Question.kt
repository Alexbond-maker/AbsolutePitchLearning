package com.alexander.chapter19.model

interface Question : Answerable, Describable {
    override fun describeAnswer(): String = correctAnswer.toString()
}
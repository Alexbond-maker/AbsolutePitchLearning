package com.alexander.chapter18.model

interface Question : Answerable, Describable {
    override fun describeAnswer(): String = correctAnswer.toString()
}
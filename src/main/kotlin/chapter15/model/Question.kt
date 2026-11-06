package com.alexander.chapter15.model

interface Question : Answerable, Describable {
    override fun describeAnswer(): String = correctAnswer.toString()
}
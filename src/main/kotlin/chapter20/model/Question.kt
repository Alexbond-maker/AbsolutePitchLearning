package com.alexander.chapter20.model

interface Question : Answerable, Describable {
    override fun describeAnswer(): String = correctAnswer.toString()
}
package com.alexander.chapter16.model

interface Question : Answerable, Describable {
    override fun describeAnswer(): String = correctAnswer.toString()
}
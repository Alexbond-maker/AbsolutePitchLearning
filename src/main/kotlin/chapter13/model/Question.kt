package com.alexander.chapter13.model

interface Question : Answerable, Describable {
    override fun describeAnswer(): String = correctAnswer.toString()
}
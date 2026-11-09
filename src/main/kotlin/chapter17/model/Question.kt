package com.alexander.chapter17.model

interface Question : Answerable, Describable {
    override fun describeAnswer(): String = correctAnswer.toString()
}
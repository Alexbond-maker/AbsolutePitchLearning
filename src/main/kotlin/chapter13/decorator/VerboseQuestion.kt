package com.alexander.chapter13.decorator


import com.alexander.chapter13.model.Note
import com.alexander.chapter13.model.Question

class VerboseQuestion(private val delegate: Question) : Question by delegate {
    override fun isCorrect(userAnswer: Note): Boolean {
        println("[LOG] проверка ответа пользователя запущена...")
        val result = delegate.isCorrect(userAnswer)
        if (result) {
            println("[LOG] видимо этот парень знает толк в музыке...")
        } else {
            println("[LOG] похоже с нами играет лузер...")
        }
        return result
    }
}
package com.alexander.chapter20.decorator


import com.alexander.chapter20.model.Note
import com.alexander.chapter20.model.Question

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
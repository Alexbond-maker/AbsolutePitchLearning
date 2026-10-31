package com.alexander.chapter13.decorator


import com.alexander.chapter13.model.Question
import com.alexander.chapter13.question.Generator

class LoggingGenerator(private val delegate: Generator) : Generator {
    override fun generate(): Question? {
        println("[LOG] Запрос на генерацию новой ноты...")
        val result = delegate.generate() ?: return null
        println("[LOG] результат: нота сгенерирована успешно!")
        return result
    }
}
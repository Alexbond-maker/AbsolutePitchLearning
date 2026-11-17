package com.alexander.chapter18.decorator


import com.alexander.chapter18.model.Question
import com.alexander.chapter18.question.Generator

class LoggingGenerator(delegate: Generator) : GeneratorDecorator(delegate) {
    override fun generate(): Question? {
        println("[LOG] Запрос на генерацию новой ноты...")
        val result = delegate.generate() ?: return null
        println("[LOG] результат: нота сгенерирована успешно!")
        return result
    }
}
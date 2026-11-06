package com.alexander.chapter15.decorator


import com.alexander.chapter15.model.Question
import com.alexander.chapter15.question.Generator

class LoggingGenerator(delegate: Generator) : GeneratorDecorator(delegate) {
    override fun generate(): Question? {
        println("[LOG] Запрос на генерацию новой ноты...")
        val result = delegate.generate() ?: return null
        println("[LOG] результат: нота сгенерирована успешно!")
        return result
    }
}
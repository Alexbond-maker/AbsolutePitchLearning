package com.alexander.chapter19.decorator

import com.alexander.chapter19.model.Question
import com.alexander.chapter19.question.Generator

class LoggingGenerator<out Q : Question>(delegate: Generator<Q>) : GeneratorDecorator<Q>(delegate) {
    override fun generate(): Q? {
        println("[LOG] Запрос на генерацию новой ноты...")
        val result = delegate.generate() ?: return null
        println("[LOG] результат: нота сгенерирована успешно!")
        return result
    }
}
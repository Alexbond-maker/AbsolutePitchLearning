package com.alexander.chapter14.decorator

import com.alexander.chapter14.question.Generator

abstract class GeneratorDecorator(protected val delegate: Generator) : Generator
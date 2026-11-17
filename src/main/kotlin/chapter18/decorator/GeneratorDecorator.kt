package com.alexander.chapter18.decorator

import com.alexander.chapter18.question.Generator

abstract class GeneratorDecorator(protected val delegate: Generator) : Generator
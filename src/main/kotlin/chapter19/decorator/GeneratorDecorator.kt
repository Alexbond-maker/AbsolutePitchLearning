package com.alexander.chapter19.decorator

import com.alexander.chapter19.question.Generator

abstract class GeneratorDecorator(protected val delegate: Generator) : Generator
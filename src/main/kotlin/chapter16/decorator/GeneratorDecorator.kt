package com.alexander.chapter16.decorator

import com.alexander.chapter16.question.Generator

abstract class GeneratorDecorator(protected val delegate: Generator) : Generator
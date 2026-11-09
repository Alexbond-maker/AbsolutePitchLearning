package com.alexander.chapter17.decorator

import com.alexander.chapter17.question.Generator

abstract class GeneratorDecorator(protected val delegate: Generator) : Generator
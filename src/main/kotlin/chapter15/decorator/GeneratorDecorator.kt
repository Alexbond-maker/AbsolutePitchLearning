package com.alexander.chapter15.decorator

import com.alexander.chapter15.question.Generator

abstract class GeneratorDecorator(protected val delegate: Generator) : Generator
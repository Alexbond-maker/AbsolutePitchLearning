package com.alexander.chapter19.decorator

import com.alexander.chapter19.model.Question
import com.alexander.chapter19.question.Generator

abstract class GeneratorDecorator<out Q : Question>(protected val delegate: Generator<Q>) : Generator<Q>
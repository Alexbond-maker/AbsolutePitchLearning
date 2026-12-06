package com.alexander.chapter20.decorator

import com.alexander.chapter20.model.Question
import com.alexander.chapter20.question.Generator

abstract class GeneratorDecorator<out Q : Question>(protected val delegate: Generator<Q>) : Generator<Q>
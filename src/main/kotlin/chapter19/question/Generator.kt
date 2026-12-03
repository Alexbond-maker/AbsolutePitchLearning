package com.alexander.chapter19.question

import com.alexander.chapter19.model.Question

interface Generator<out Q : Question> {
    fun generate() : Q?
}
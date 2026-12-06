package com.alexander.chapter20.question

import com.alexander.chapter20.model.Question

interface Generator<out Q : Question> {
    fun generate() : Q?
}
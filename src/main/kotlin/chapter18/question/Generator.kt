package com.alexander.chapter18.question

import com.alexander.chapter18.model.Question

interface Generator {
    fun generate() : Question?
}
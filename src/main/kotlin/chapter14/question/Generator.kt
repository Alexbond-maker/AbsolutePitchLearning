package com.alexander.chapter14.question

import com.alexander.chapter14.model.Question

interface Generator {
    fun generate() : Question?
}
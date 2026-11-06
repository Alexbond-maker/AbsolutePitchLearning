package com.alexander.chapter15.question

import com.alexander.chapter15.model.Question

interface Generator {
    fun generate() : Question?
}
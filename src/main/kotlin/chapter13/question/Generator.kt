package com.alexander.chapter13.question

import com.alexander.chapter13.model.Question

interface Generator {
    fun generate() : Question?
}
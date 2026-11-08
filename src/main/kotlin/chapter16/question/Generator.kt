package com.alexander.chapter16.question

import com.alexander.chapter16.model.Question

interface Generator {
    fun generate() : Question?
}
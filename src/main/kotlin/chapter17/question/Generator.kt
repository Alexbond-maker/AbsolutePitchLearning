package com.alexander.chapter17.question

import com.alexander.chapter17.model.Question

interface Generator {
    fun generate() : Question?
}
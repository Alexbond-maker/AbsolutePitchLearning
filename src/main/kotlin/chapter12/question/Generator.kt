package chapter12.question

import com.alexander.chapter13.model.Question

interface Generator {
    fun generate() : chapter12.question.Question?
}
package chapter12.question

import chapter12.model.Answerable
import chapter12.model.Describable

interface Question : Answerable, Describable {
    override fun describeAnswer(): String = correctAnswer.toString()
}
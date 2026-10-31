package chapter12.exercise01

import chapter12.model.Answerable
import chapter12.model.Describable


interface Question : Answerable, Describable {
    override fun describeAnswer(): String = correctAnswer.toString()
}
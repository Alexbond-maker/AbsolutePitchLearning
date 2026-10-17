package com.alexander.miniProjects.noteTrainerV1

import com.alexander.chapter04.exercise01.Note

class Exercise(val question: Note, val answer: Note){

    fun isCorrect(): Boolean = question.isSameAs(answer)

}
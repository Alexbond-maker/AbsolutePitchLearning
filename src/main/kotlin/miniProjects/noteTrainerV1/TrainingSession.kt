package com.alexander.miniProjects.noteTrainerV1

import com.alexander.chapter04.exercise01.Note


object TrainingSession{
    val statistic = Statistic()
        fun start(userAnswer: Note): Boolean{

            // Сгенерировать вопрос
            val question = Generator.genNote() ?: return false

            // Передать вопрос и ответ пользователя упражнению
            // добавить результат в статистику
            if( Exercise(question, userAnswer).isCorrect()) {
                statistic.correct++
                print("Верно! ")
            } else {
                statistic.wrong++
                print("Вы ошиблись. ")
            }
            println("Правильный ответ $question")
            return true
        }

        fun stop(){
            // Вывести статистику
            println("Training session stoped")
            println("Правильных ответов: ${statistic.correct}\nОшибок: ${statistic.wrong}")
        }
    }

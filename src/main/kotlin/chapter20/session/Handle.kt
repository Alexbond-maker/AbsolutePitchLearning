package com.alexander.chapter20.session

import com.alexander.chapter20.audio.Player

import com.alexander.chapter20.statistics.Statistics

object Handle {

    suspend fun handleEvent(event: GameEvent, statistics: Statistics) {
        when (event) {
            is GameEvent.QuestionGenerated -> {
                Player.play(event.question.correctAnswer)
                println("Что вы сейчас услышали?")
            }

            is GameEvent.AnswerChecked -> {

                if(event.isCorrect) {
                    statistics.incrementCorrect()
                    println("Верно!")
                } else {
                    statistics.incrementWrong()
                    statistics.recordMistake(event.question.correctAnswer)
                    println("Ошибочка!")
                }
                println("Было загадано: ${event.question.correctAnswer}")
            }


            is GameEvent.GameOver ->
                statistics.apply {
                    val (correct, wrong) = event.result
                    println("Правильных: $correct, ошибок: $wrong")
                    topMistakes(3).forEach { (note, count) ->
                        val word = when {
                            count % 100 in 11..14 -> "ошибок"
                            count % 10 == 1       -> "ошибка"
                            count % 10 in 2..4    -> "ошибки"
                            else                  -> "ошибок"
                        }
                        println("$note -> $count $word")
                    }
                    println("Процент правильных ответов: ${this.getResult().getAccuracy()} %")
                }
            is GameEvent.TimeExpired -> {
                statistics.incrementWrong()
                statistics.recordMistake(event.question.correctAnswer)
                println("Время вышло. Вы не успели ответить.")
                println("Правильный ответ: ${event.question.correctAnswer}")
            }

        }
    }
}
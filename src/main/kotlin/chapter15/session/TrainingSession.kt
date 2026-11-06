package com.alexander.chapter15.session

import com.alexander.chapter15.audio.Player
import com.alexander.chapter15.decorator.LoggingGenerator
import com.alexander.chapter15.decorator.VerboseQuestion
import com.alexander.chapter15.input.toNote
import com.alexander.chapter15.question.Generator
import com.alexander.chapter15.question.NoteGenerator
import com.alexander.chapter15.settings.Settings
import com.alexander.chapter15.statistics.Statistics


object TrainingSession {
    private val statistics = Statistics()

    private val generator: Generator = LoggingGenerator(
        NoteGenerator(
            Settings.lowestMidiNumber, Settings.highestMidiNumber, Settings.allowSharps
        )
    )

    fun start() {
        while (true) {
            // Сгенерировать вопрос
            val rawQuestion = generator.generate() ?: run {
                println("Не удалось подобрать ноту. Проверьте настройки диапазона и allowSharps.")
                break
            }
            val question = VerboseQuestion(rawQuestion)
            // Воспроизвести вопрос
            Player.play(question.correctAnswer)
            // Получить ответ пользователя
            println("Какая нота была загадана?")
            // 1. readlnOrNull() берет строку (или null).
            // 2. ?.toNote() парсит её в ноту (или null).
            // 3. ?.let { ... } // Сверить ответ с вопросом
            // 4. ?: run { ...// Возвращаемся в начало цикла } обрабатывает ошибку, если что-то пошло не так.
            val answerIsCorrect = readlnOrNull()?.toNote()?.let { question.isCorrect(it) } ?: run {
                println(
                    "Ошибка парсера.\n" + "Введите ноту в формате [Нота][Диез][Октава]"
                )
                continue
            }

            // если верно, то увеличить счётчик правильных ответов statistics.incrementCorrect()
            // если ошибка, то увеличить счётчик неправильных ответов +
            // занести ноту в мапу mistakesCounter
            //statistics.recordMistake(question.correctAnswer)
            if (answerIsCorrect) {
                statistics.incrementCorrect()
                println("Верно! ")
            } else {
                statistics.incrementWrong()
                statistics.recordMistake(question.correctAnswer)
                println("Ошибочка вышла. ")
            }
            println("Была загадана нота ${question.describeAnswer()}")
            println("Хотите продолжить? y / n")
            val userEndSession = readlnOrNull() ?: continue
            // если пользователь ввёл 'n'
            // игра окончена
            // вывод топ-3 ошибок
            if (userEndSession.equals("n", ignoreCase = true)) {
                statistics.apply {
                    val (correct, wrong) = getResult()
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
                println("Нажмите Enter для выхода...")
                readlnOrNull()
                break
            }

        }
    }
}
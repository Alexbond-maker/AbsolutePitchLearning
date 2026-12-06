package com.alexander.chapter20.session


import com.alexander.chapter20.decorator.LoggingGenerator
import com.alexander.chapter20.decorator.VerboseQuestion
import com.alexander.chapter20.input.InvalidNoteException
import com.alexander.chapter20.input.toNote
import com.alexander.chapter20.question.Generator
import com.alexander.chapter20.question.NoteGenerator
import com.alexander.chapter20.settings.Settings
import com.alexander.chapter20.statistics.Statistics


object TrainingSession {
    private val statistics = Statistics()
    private val generator = LoggingGenerator(
        NoteGenerator(
            Settings.lowestMidiNumber, Settings.highestMidiNumber, Settings.allowSharps
        )
    )


   suspend fun start() {

        while (true) {
            // Сгенерировать вопрос
            val rawQuestion = generator.generate() ?: run {
                println("Не удалось подобрать ноту. Проверьте настройки диапазона и allowSharps.")
                break
            }
            val question = VerboseQuestion(rawQuestion)

            val eventQuestionGenerated = GameEvent.QuestionGenerated(question)

            Handle.handleEvent(eventQuestionGenerated, statistics)

            // Получить ответ пользователя

            // 1. readlnOrNull() берет строку (или null).
            val userInput = readlnOrNull() ?: continue
            val answerIsCorrect = try {
                val userAnswer = userInput.toNote()
                question.isCorrect(userAnswer)
            } catch (e: InvalidNoteException) {
                println("Ошибка ввода: ${e.message}")
                continue
            }

            val eventAnswerChecked = GameEvent.AnswerChecked(answerIsCorrect, question)

            Handle.handleEvent(eventAnswerChecked, statistics)


            println("Хотите продолжить? y / n")
            val userEndSession = readlnOrNull() ?: continue
            // если пользователь ввёл 'n'
            // игра окончена
            if (userEndSession.equals("n", ignoreCase = true)) {
                val handleGameOver = GameEvent.GameOver(statistics.getResult())
                Handle.handleEvent(handleGameOver, statistics)

                println("Нажмите Enter для выхода...")
                readlnOrNull()
                break
            }

        }
    }
}

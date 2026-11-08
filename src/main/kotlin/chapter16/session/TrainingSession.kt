package com.alexander.chapter16.session


import com.alexander.chapter16.decorator.LoggingGenerator
import com.alexander.chapter16.decorator.VerboseQuestion
import com.alexander.chapter16.input.toNote
import com.alexander.chapter16.question.Generator
import com.alexander.chapter16.question.NoteGenerator
import com.alexander.chapter16.settings.Settings
import com.alexander.chapter16.statistics.Statistics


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

            val eventQuestionGenerated = GameEvent.QuestionGenerated(question)

            Handle.handleEvent(eventQuestionGenerated, statistics)

            // Получить ответ пользователя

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

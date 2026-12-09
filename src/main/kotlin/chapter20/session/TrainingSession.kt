package com.alexander.chapter20.session

import com.alexander.chapter20.decorator.LoggingGenerator
import com.alexander.chapter20.decorator.VerboseQuestion
import com.alexander.chapter20.input.InvalidNoteException
import com.alexander.chapter20.input.toNote
import com.alexander.chapter20.question.NoteGenerator
import com.alexander.chapter20.settings.Settings
import com.alexander.chapter20.statistics.Statistics
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull

class TrainingSession(private val scope: CoroutineScope) {

    private val statistics = Statistics()
    private val generator = LoggingGenerator(
        NoteGenerator(
            Settings.lowestMidiNumber, Settings.highestMidiNumber, Settings.allowSharps
        )
    )
    private var openRead: Deferred<String?>? = null
    private suspend fun readLineOffMainThread(): String? = withContext(Dispatchers.IO) {
        readlnOrNull()
    }
    private suspend fun readInputWithTimeout(): String? {
        // Если чтение ещё не открыто, создаём его и сохраняем ссылку на уже запущенный async
        if(openRead == null) {
            openRead = scope.async(Dispatchers.IO) { readlnOrNull() }
        }
        // Если чтение было открыто ранее и в openRead уже хранится ссылка на открытый поток async,
        // но пользователь не успел ввести значение, то используем его повторно
        val result = withTimeoutOrNull(Settings.answerTimeoutMs) { openRead?.await() }
        // Если пользователь успел что-то ввести нужно закрыть ввод
        if(result != null) {
            openRead = null
        }
        return result
    }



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

            val userInput = readInputWithTimeout()

            if(userInput == null) {
                Handle.handleEvent(GameEvent.TimeExpired(question), statistics)
                continue
            }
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
            val userEndSession = readLineOffMainThread() ?: continue
            // если пользователь ввёл 'n'
            // игра окончена
            if (userEndSession.equals("n", ignoreCase = true)) {
                val handleGameOver = GameEvent.GameOver(statistics.getResult())
                Handle.handleEvent(handleGameOver, statistics)

                println("Нажмите Enter для выхода...")
                readLineOffMainThread()
                break
            }

        }
    }
}

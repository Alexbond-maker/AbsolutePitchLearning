package com.alexander.chapter20.session

import com.alexander.chapter20.decorator.LoggingGenerator
import com.alexander.chapter20.decorator.VerboseQuestion
import com.alexander.chapter20.input.InvalidNoteException
import com.alexander.chapter20.input.toNote
import com.alexander.chapter20.model.Note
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
        // Если пользователь успел что-то ввести, значит, чтение завершилось и нужно удалить на него ссылку;
        // конверт уже вскрыт (строка получена, любая, хоть мусор) → он отработал, нужен новый
        if(result != null) {
           openRead = null
        }
        return result
    }

    private suspend fun getUserAnswer(): Note? {
        while(true) {
            // Если время вышло и пользователь не успел - null
            val userAnswer = readInputWithTimeout() ?: return null
            try {
                // Конвертировать ввод в ноту
                return userAnswer.toNote()
            } catch (e: InvalidNoteException) {
                println("Ошибка ввода: ${e.message}")
                println("Пример правильного ввода: C#3 или C3")
                println("Введите ноту ещё раз: ")
            }
        }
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

            val userAnswer = getUserAnswer()

            if(userAnswer == null) {
                Handle.handleEvent(GameEvent.TimeExpired(question), statistics)
                continue
            }
            val answerIsCorrect = question.isCorrect(userAnswer)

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

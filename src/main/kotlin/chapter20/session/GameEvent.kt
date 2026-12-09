package com.alexander.chapter20.session

import com.alexander.chapter20.model.Question
import com.alexander.chapter20.statistics.GameResult

sealed interface GameEvent{
    // Событие: нота сгенерирована (содержит саму ноту)
    data class QuestionGenerated(val question: Question): GameEvent
    // Событие: ответ проверен (содержит флаг правильности и загаданную ноту)
    data class AnswerChecked(val isCorrect: Boolean, val question: Question): GameEvent
    // Событие: Время для ответа вышло (содержит правильный ответ)
    data class TimeExpired(val question: Question) : GameEvent
    // Событие: игра окончена (содержит итоговый результат)
    data class GameOver(val result: GameResult): GameEvent
}
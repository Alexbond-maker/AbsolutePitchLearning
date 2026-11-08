package com.alexander.chapter16.session

import com.alexander.chapter16.model.Note
import com.alexander.chapter16.model.Question
import com.alexander.chapter16.statistics.GameResult

sealed interface GameEvent{
    // Событие: нота сгенерирована (содержит саму ноту)
    data class QuestionGenerated(val question: Question): GameEvent
    // Событие: ответ проверен (содержит флаг правильности и загаданную ноту)
    data class AnswerChecked(val isCorrect: Boolean, val question: Question): GameEvent
    // Событие: игра окончена (содержит итоговый результат)
    data class GameOver(val result: GameResult): GameEvent
    data class TimeExpired(val question: Question) : GameEvent
}
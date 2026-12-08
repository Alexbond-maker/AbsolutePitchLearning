package com.alexander.chapter20.settings

object Settings{
    val lowestMidiNumber: Int = 48
    val highestMidiNumber: Int = 59
    val noteVelocity: Int = 90      // громкость звучания ноты (0..127)
    val noteDurationMs: Long = 800 // длительность ноты в миллисекундах
    val answerTimeoutMs: Long = 5000 // время на ответ в миллисекундах
    val instrumentNumber: Int = 0  // номер инструмента (0..127)
    val allowSharps: Boolean = true // разрешить или запретить диезы


    init {
        require(lowestMidiNumber in 12..127) { "Low MIDI Number must be between 12 and 127" }
        require(highestMidiNumber in 12..127) { "High MIDI Number must be between 12 and 127" }
        require(lowestMidiNumber <= highestMidiNumber) { "Low MIDI Number must be <= high MIDI Number" }
        require(noteVelocity in 0..127) { "Note velocity must be between 0 and 127" }
        require(noteDurationMs > 0) { "Note duration must be > 0" }
        require(instrumentNumber in 0..127) { "Instrument number must be between 0 and 127" }
    }
}
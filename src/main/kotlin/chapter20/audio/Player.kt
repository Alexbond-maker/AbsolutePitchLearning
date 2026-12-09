package com.alexander.chapter20.audio

import com.alexander.chapter20.model.Note
import com.alexander.chapter20.settings.Settings
import kotlinx.coroutines.delay
import javax.sound.midi.MidiSystem

object Player{
    // Запросить синтезатор
    private val synth = MidiSystem.getSynthesizer()
    // Запросить канал
    private val channel = synth.channels[0]
    init {
        // Открыть синтезатор
        synth.open()
        // Запросить инструмент для канала
        channel.programChange(Settings.instrumentNumber)
    }

    suspend fun play(note: Note) {
        // Включить проигрывание ноты
        channel.noteOn(note.midiNumber, Settings.noteVelocity)
        try {
            // Приостановить корутину на 800 мс
            delay(Settings.noteDurationMs)
        } finally {
            // Выключить проигрывание ноты
            channel.noteOff(note.midiNumber, Settings.noteVelocity)
        }

    }
}
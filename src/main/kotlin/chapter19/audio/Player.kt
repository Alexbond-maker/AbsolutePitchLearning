package com.alexander.chapter19.audio

import com.alexander.chapter19.model.Note
import com.alexander.chapter19.settings.Settings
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

    fun play(note: Note) {
        // Включить проигрывание ноты
        channel.noteOn(note.midiNumber, Settings.noteVelocity)
        // Задержка потока на 800 мс
        Thread.sleep(Settings.noteDurationMs)
        // Выключить проигрывание ноты
        channel.noteOff(note.midiNumber, Settings.noteVelocity)
    }
}
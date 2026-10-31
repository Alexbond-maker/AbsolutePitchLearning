package com.alexander.chapter11.exercise01

class SynthConfig{
    var instrument: String = "Piano"
    var volume: Int = 80
    var reverbLevel: Int = 0
    var isMuted: Boolean = false
}

fun configureSynth(): SynthConfig {
    return SynthConfig().apply {
        instrument = "Electric Guitar"
        volume = 120
        reverbLevel = 50
    }
}

fun runChapter11Exercise01() {
    val synth = configureSynth()
    println(synth.instrument)
    println(synth.volume)
    println(synth.reverbLevel)
}
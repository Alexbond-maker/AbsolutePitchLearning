package com.alexander.chapter19.question

import com.alexander.chapter19.model.Question

abstract class BaseGenerator(
    protected val lowestMidi: Int,
    protected val highestMidi: Int,
    protected val allowSharps: Boolean
) : Generator {
    init {
        require(lowestMidi in 12..127) { "lowestMidi out of range: $lowestMidi" }
        require(highestMidi in 12..127) { "highestMidi out of range: $highestMidi" }
        require(lowestMidi <= highestMidi) { "lowestMidi ($lowestMidi) must be <= highestMidi ($highestMidi)" }
    }

    abstract override fun generate(): Question?
}

package com.alexander.chapter20.question

import com.alexander.chapter20.model.Question

abstract class BaseGenerator<out Q : Question>( // <-- ограничение пишется ТОЛЬКО ЗДЕСЬ
    protected val lowestMidi: Int,
    protected val highestMidi: Int,
    protected val allowSharps: Boolean
) : Generator<Q> {  // <-- а здесь передаётся просто Q
    init {
        require(lowestMidi in 12..127) { "lowestMidi out of range: $lowestMidi" }
        require(highestMidi in 12..127) { "highestMidi out of range: $highestMidi" }
        require(lowestMidi <= highestMidi) { "lowestMidi ($lowestMidi) must be <= highestMidi ($highestMidi)" }
    }

    abstract override fun generate(): Q?
}

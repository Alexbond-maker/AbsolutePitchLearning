package com.alexander.chapter15.question

import com.alexander.chapter15.model.Note
import com.alexander.chapter15.model.Question

class NoteGenerator(
    lowestMidi: Int,
    highestMidi: Int,
    allowSharps: Boolean) : BaseGenerator(
        lowestMidi,
        highestMidi,
        allowSharps
    ) {

    override fun generate(): Question? {
       return  (lowestMidi..highestMidi).mapNotNull { Note.fromMidiNumber(it) }
           .filter { allowSharps || !it.name.isBlack}
           .randomOrNull()
           ?.let{
               NoteQuestion(it)
           }
    }
}
package com.alexander.chapter19.question

import com.alexander.chapter19.model.Note
import com.alexander.chapter19.model.NoteQuestion
import com.alexander.chapter19.model.Question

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
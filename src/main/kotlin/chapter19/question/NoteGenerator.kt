package com.alexander.chapter19.question

import com.alexander.chapter19.model.Note
import com.alexander.chapter19.model.NoteQuestion

class NoteGenerator(
    lowestMidi: Int,
    highestMidi: Int,
    allowSharps: Boolean) : BaseGenerator<NoteQuestion>(
        lowestMidi,
        highestMidi,
        allowSharps
    ) {

    override fun generate(): NoteQuestion? {
       return  (lowestMidi..highestMidi).mapNotNull { Note.fromMidiNumber(it) }
           .filter { allowSharps || !it.name.isBlack}
           .randomOrNull()
           ?.let{
               NoteQuestion(it)
           }
    }
}
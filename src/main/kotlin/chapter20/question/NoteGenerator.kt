package com.alexander.chapter20.question

import com.alexander.chapter20.model.Note
import com.alexander.chapter20.model.NoteQuestion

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
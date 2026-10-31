package chapter12.question

import chapter12.model.Note




class NoteGenerator(
    private val lowestMidi: Int,
    private val highestMidi: Int,
    private val allowSharps: Boolean) : Generator {
    init {
        require(lowestMidi in 12..127) { "lowestMidi out of range: $lowestMidi" }
        require(highestMidi in 12..127) { "highestMidi out of range: $highestMidi" }
        require(lowestMidi <= highestMidi) { "lowestMidi ($lowestMidi) must be <= highestMidi ($highestMidi)" }
    }
    override fun generate(): Question? {
       return  (lowestMidi..highestMidi).mapNotNull { Note.fromMidiNumber(it) }
           .filter { allowSharps || !it.name.isBlack}
           .randomOrNull()
           ?.let{
               NoteQuestion(it)
           }
    }
}
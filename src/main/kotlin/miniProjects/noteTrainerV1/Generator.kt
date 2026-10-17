package com.alexander.miniProjects.noteTrainerV1

import com.alexander.chapter04.exercise01.Note
import kotlin.random.Random

class Generator(){
    companion object {
        fun genNote(): Note?{
            // Random.nextInt(48, 72) даёт MIDI-номера от C3 (36) до B5 (71).
            return Note.fromMidiNumber(Random.nextInt(36, 72))
        }
    }
}
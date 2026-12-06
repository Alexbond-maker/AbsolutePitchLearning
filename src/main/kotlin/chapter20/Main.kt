package com.alexander.chapter20

import com.alexander.chapter20.session.TrainingSession
import kotlinx.coroutines.runBlocking


fun main(){
    runBlocking { TrainingSession.start() }
}
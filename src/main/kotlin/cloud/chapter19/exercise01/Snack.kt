package com.alexander.cloud.chapter19.exercise01

open class Snack
class CandyBar: Snack()
class TrailMix: Snack()

class Box<T: Snack>(private var content: T) {
    fun getContent(): T = content
    fun putContent(newContent: T) { content = newContent }
}

fun viewContents(box: Box<out Snack>) {
    println(box.getContent())
    // box.putContent(CandyBar()) ошибка, потому что за ярлычком Box<out Snack> может стоять объект Box<TrailMix> (коробка для смеси).
    // Класть батончик в коробку для смеси нельзя
}
fun replenishTheContents(box: Box<in CandyBar>){
    box.putContent(CandyBar())
    // val candy: CandyBar = box.getContent() ошибка потому что из коробки можно достать не только батончик,
    // а ещё что-либо более общее, подходящее под определение "закуска" или просто другую закуску,
    // а переменная candy объявлена с типом "Батончик".
}
fun main(args: Array<String>) {
    val boxCandyBar = Box<CandyBar>(CandyBar())
    viewContents(boxCandyBar)
    val boxSnack = Box<Snack>(Snack())
    replenishTheContents(boxSnack)
}


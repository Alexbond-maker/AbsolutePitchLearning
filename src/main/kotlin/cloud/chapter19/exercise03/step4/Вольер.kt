package com.alexander.cloud.chapter19.exercise03.step4

class Вольер<out Ж>(private var жилец: Ж) {
    fun посмотреть(): Ж = жилец
    /*
    fun поселить(новый: Ж) { жилец = новый }  ошибка: Параметр типа Ж объявлен с модификатором out,
    но используется в позиции in (в типе Ж класса Вольер<out Ж>).*/

}
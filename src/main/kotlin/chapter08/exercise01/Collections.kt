package com.alexander.chapter08.exercise01

/*
Задание:

Создайте неизменяемый список notes из 7 нот: "C", "D", "E", "F", "G", "A", "B".

Создайте изменяемый список trained из трёх любых нот (например, "C", "E", "G").

Добавьте в trained две ноты через .add(...). Проверьте размер через .size.

Удалите одну через .remove(...).

Попробуйте сделать notes.add("X"). Что произойдёт? Запишите ответ себе.

Создайте множество uniqueNotes из списка notes через setOf(...). Проверьте размер.

Создайте изменяемое множество mutableUnique через mutableSetOf(...). Добавьте одну ноту.
Попробуйте добавить ту же ноту ещё раз. Что произойдёт? Запишите.*/

fun runCollectionsExercise01(){
    val listNotes = listOf("C", "D", "E", "F", "G", "A", "B")
    val trained = mutableListOf<String>("C", "E", "G")
    trained.add("B")
    trained.add("C")
    println("Размер изменяемого списка \"trained\": ${trained.size}")
    trained.remove("C")
    println(trained)
    /*listNotes.add("X")*/ // Ошибка компиляции, т. к. список - неизменяемый
    val uniqueNotes = setOf<String>("C", "D", "E", "F", "G", "A", "B")
    println("Размер коллекции uniqueNotes: ${uniqueNotes.size}")
    val mutableUnique: MutableSet<String> = mutableSetOf("C", "D", "E", "F", "G", "A", "B")
    mutableUnique.add("C") // нота "С" не добавилась, т.к. она уже есть в коллекции
    println(mutableUnique)
}
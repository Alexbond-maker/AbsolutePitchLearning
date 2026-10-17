package com.alexander.chapter08.exercise07

fun runCollectionsExercise07() {
    // Создайте список list = listOf("C", "C", "E", "C", "G", "E").
    val list = listOf("C", "C", "E", "C", "G", "E")
    // Создайте множество set = setOf("C", "C", "E", "C", "G", "E") — тот же литерал.
    val set = setOf("C", "C", "E", "C", "G", "E")
    // Выведите размер обоих. Что заметили?
    println("Collection list size = ${list.size}") // 6
    println("Collection set size = ${set.size}")    // 3 (удалились дубликаты)
    // Проверьте list.contains("C") и set.contains("C") — одинаково?
    println("Collection list contains \"C\" = ${list.contains("C")}")
    println("Collection set contains \"C\" = ${set.contains("C")}")
    // Попробуйте list[0] и set[0]. Что произойдёт со множеством?
    println("Collection list[0] = ${list[0]}")
    // println("Collection set[0] = ${set[0]} ") ошибка. У множества set нет индексов. Это не упорядоченное множество
    // Попробуйте list.getOrNull(0) и set.getOrNull(0). Что произойдёт со множеством?
    println("Collection list.getOrNull(0) = ${list.getOrNull(0)}")
    // println("Collection set[0] = ${set.getOrNull(0)}") функция getOrNull() отсутствует.
    // Преобразуйте список в множество: list.toSet() — размер?
    println("Collection list.toSet().size = ${list.toSet().size}")
    // Преобразуйте множество в список: set.toList() — размер? Что стало с порядком?
    println("Collection set.toList() = ${set.toList()} size = ${set.toList().size}")


}
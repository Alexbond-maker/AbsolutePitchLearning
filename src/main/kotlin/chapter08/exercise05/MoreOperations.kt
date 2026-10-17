package com.alexander.chapter08.exercise05

val notes = listOf("C", "E", "G", "C", "E", "C", "B", "A", "G")
fun runCollectionsExercise05(){
    // sorted() — по алфавиту.
    val sortNotes = notes.sorted()
    println(sortNotes)
    //sortedDescending() — обратный порядок.
    val sortedDescendingNotes = notes.sortedDescending()
    println(sortedDescendingNotes)
    // distinct() — убрать дубликаты.
    val distinctNotes = notes.distinct()
    println(distinctNotes)
    // reversed() — перевернуть как есть (не сортировать!).
    val reverseList = notes.reversed()
    println(reverseList)
    // take(3) — первые три.
    val take = notes.take(3)
    println(take)
    // drop(3) — без первых трёх.
    val drop = notes.drop(3)
    println(drop)
    // takeLast(2) — последние два.
    val takeLast2 = notes.takeLast(2)
    println(takeLast2)
    // dropLast(2) — без последних двух.
    val dropLast2 = notes.dropLast(2)
    println(dropLast2)
    // distinct().sorted() — уникальные + сортировка.
    val distinctSortNotes = notes.distinct().sorted()
    println(distinctSortNotes)
    // sorted().distinct().reversed().take(3) — цепочка из четырёх операций.
    val sortDistReversTake3 = notes.sorted().distinct().reversed().take(3)
    println(sortDistReversTake3)

    val small = listOf("A", "B", "C")
    println(small.sorted().reversed())      // [C, B, A]
    println(small.sortedDescending())       // [C, B, A]
}


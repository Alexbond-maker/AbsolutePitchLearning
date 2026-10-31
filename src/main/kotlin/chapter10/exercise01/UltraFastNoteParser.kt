package com.alexander.chapter10.exercise01

import com.alexander.chapter04.exercise01.Note
import com.alexander.chapter04.exercise01.NoteName
import com.alexander.chapter04.exercise01.Octave

/*
Как двигаться по этому плану:

1. Создайте у себя в проекте пустой файл и вставьте туда этот шаблон.
2. Начните с метода findCleanBounds. Напишите те два цикла while, о которых мы говорили.
3. Перейдите к isValidLength — там буквально одна строчка с условием.
4. Затем поочередно реализуйте extractNoteName и extractOctaveNumber.
Благодаря такой структуре вы точно не запутаетесь в индексах, а код будет выглядеть профессионально и аккуратно.
Какой из этих маленьких методов вам кажется самым сложным для реализации? Если хотите, мы можем написать код для любого конкретного шага вместе, или вы попробуете заполнить их самостоятельно?
*/
// Вспомогательный мини-класс (Data Class) для хранения двух индексов
private data class Bounds(val start: Int, val end: Int)

fun String.toNote(): Note? {
    // ШАГ 1. Находим границы текста без пробелов
    val bounds = findCleanBounds(this)

    // ШАГ 2. Проверяем длину чистой строки
    val length = bounds.end - bounds.start + 1
    if (!isValidLength(length)) return null

    // ШАГ 3. Валидируем и извлекаем компоненты ноты
    val displayName = extractNoteName(this, bounds.start, length) ?: return null
    val octaveNum = extractOctaveNumber(this, bounds.end) ?: return null

    // ШАГ 4. Финальная сборка объекта ноты через ваши доменные модели
    val name = NoteName.findByDisplayName(displayName) ?: return null
    val octave = Octave.fromNumber(octaveNum) ?: return null

    return Note.of(name, octave)
}

/**
 * 1. Функция очистки от пробелов.
 * Двигает указатели слева и справа, возвращая объект с чистыми границами текста.
 */
private fun findCleanBounds(input: String): Bounds {
    var start = 0
    var end = input.length - 1

    // Пока позиция start меньше или равна end и код символа в позиции start
    // меньше или равен коду пробела (32) (все коды меньше 32 принадлежат пробельным символам)
    // двигаем start вправо
    while (start <= end && input[start] <= ' ') start++
    // цикл while, который двигает `end` влево, пока символ <= ' '
    while (end >= start && input[end] <= ' ') end--
    return Bounds(start, end)
}

/**
 * 2. Функция валидации длины.
 * Проверяет, может ли чистая строка быть музыкальной нотой.
 */
private fun isValidLength(length: Int): Boolean {
    // Верните true, только если длина равна строго 2 или 3. Иначе false.
    return length in 2..3
}

/**
 * 3. Функция извлечения имени ноты.
 * Проверяет первую букву и знак диеза, возвращает готовую строку (например, "C" или "C#").
 * Вместо интерполяции " $firstSymbol" для одиночного символа лучше использовать метод toString(),
 * а длинное условие в конце можно сделать более читаемым с помощью if:
 */
private fun extractNoteName(input: String, start: Int, length: Int): String? {
    // Извлеките символ по индексу `start` и переведите его в верхний регистр через `uppercaseChar()`
    val firstSymbol = input[start].uppercaseChar()
    // Проверьте, входит ли этот символ в диапазон от 'A' до 'G'. Если нет — верните null.
    if(firstSymbol !in 'A'..'G') return null
    // Если length == 2, просто верните эту букву в виде строки.
    if(length == 2) return firstSymbol.toString()
    // Если длина 3, проверяем диез
    if(input[start + 1] == '#') return "$firstSymbol#"
    return null
}

/**
 * 4. Функция извлечения номера октавы.
 * Проверяет самый последний символ и переводит его в число.
 */
private fun extractOctaveNumber(input: String, end: Int): Int? {
    // Возьмите символ по индексу `end`
    val endSymbol = input[end]
    // Проверьте, что символ находится в диапазоне цифр от '0' до '9'. Если нет — верните null.
    if(endSymbol !in '0'..'9') return null
    // Переведите символ в число с помощью `digitToInt()` и верните его.
    return endSymbol.digitToInt()
}

fun runExtensionExercise01(){
    println("C4".toNote()) // Ожидается С4
    println("  C4  ".toNote()) // Ожидается С4 (отсекаются пробелы)
    println("X9".toNote()) // null
    println("C44".toNote()) // 3 символа но нет диеза
}
# Задание 11.4. run — Вычисление описания ноты

**Глава:** 11 — Scope Functions (Функции области видимости)  
**Цель:** Научиться применять функцию `run` 
для группировки вычислений на основе контекстного объекта и лаконичного форматирования строк.

## Теория (`run` "на пальцах")
Функция `run` объединяет в себе свойства `let` и `apply`. 
Как и в `apply`, внутри блока кода контекстный объект доступен через ключевое слово `this`, 
что позволяет обращаться к его свойствам и методам напрямую (без префиксов `it.`). 
Как и `let`, функция `run` **возвращает результат выполнения последней строчки** внутри своего блока.

Это делает `run` идеальным выбором, когда нужно взять один объект, выполнить с его свойствами ряд вычислений 
и вернуть полученный результат (например, сформировать строку).

---

## Задание

1. В проекте `AbsolutePitchLearning` создайте файл `src/main/kotlin/chapter11/exercise04/RunExercise.kt`.
2. Реализуйте функцию `getNoteDetails(note: Note): String`.
3. Внутри функции примените `note.run { ... }`.
4. Используя прямой доступ к свойствам ноты (благодаря области видимости `run`), вычислите и верните строку следующего формата:  
   `"Нота $name${octave.number} находится в октаве ${octave.number}. Черная клавиша? $isBlack"`

*Примечание: Используйте уже существующее в проекте свойство-расширение `Note.isBlack` из задания 10.2 / 10.5. 
Внутри `run` к нему можно обращаться напрямую как к `isBlack`.*

---

## Реализация решения (`RunExercise.kt`)

```kotlin
package com.alexander.chapter11.exercise04

import com.alexander.chapter04.exercise01.Note
import com.alexander.chapter10.exercise02.isBlack // Импортируем расширение из 10-й главы

/**
 * Вычисляет текстовое описание характеристик ноты.
 */
fun getNoteDetails(note: Note): String {
    return note.run {
        // Внутри run свойства name, octave и расширение isBlack доступны напрямую
        "Нота $name${octave.number} находится в октаве ${octave.number}. Черная клавиша? $isBlack"
    }
}
```

---

## Проверка работы (Самоконтроль)

Добавьте функцию запуска в `RunExercise.kt`, чтобы протестировать логику:

```kotlin
fun runChapter11Exercise04() {
    val note1 = Note(com.alexander.chapter04.exercise01.NoteName.F_SHARP, com.alexander.chapter04.exercise01.Octave.ONE_LINE_OCTAVE) // F#4
    val note2 = Note(com.alexander.chapter04.exercise01.NoteName.C, com.alexander.chapter04.exercise01.Octave.TWO_LINE_OCTAVE)       // C5

    println(getNoteDetails(note1))
    println(getNoteDetails(note2))
}
```

Для проверки вызовите `runChapter11Exercise04()` внутри функции `main()` в файле `src/main/kotlin/Main.kt`.

**Ожидаемый вывод в консоли:**
```text
Нота F#4 находится в октаве 4. Черная клавиша? true
Нота C5 находится в октаве 5. Черная клавиша? false
```

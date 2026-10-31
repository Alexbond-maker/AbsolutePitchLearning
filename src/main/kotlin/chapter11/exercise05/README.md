# Задание 11.5. with — Вывод информации о ноте в консоль

**Глава:** 11 — Scope Functions (Функции области видимости)  
**Цель:** Научиться использовать функцию `with` для группировки вызовов 
и обращения к свойствам объекта без создания промежуточных переменных.

## Теория (`with` "на пальцах")
Функция `with` очень похожа на функцию `run`: 
внутри её блока контекстный объект точно так же доступен через ключевое слово `this`, 
что позволяет писать имена свойств и методов напрямую (например, просто `name` вместо `note.name`).

Главное отличие заключается в том, что `with` **не является функцией-расширением**. 
Объект передается в неё напрямую в качестве обычного аргумента: `with(receiver) { ... }`. 
Её удобно использовать, когда объект уже создан и вам нужно выполнить над ним группу последовательных действий 
(например, вывести несколько его свойств в консоль), не возвращая никакого значения (`Unit`).

---

## Задание

1. В проекте `AbsolutePitchLearning` создайте файл `src/main/kotlin/chapter11/exercise05/WithExercise.kt`.
2. Реализуйте функцию `printNoteInfo(note: Note)`.
3. Внутри функции вызовите блок `with(note) { ... }`.
4. Напрямую обращаясь к свойствам `name`, `octave` и `midiNumber`, выведите в консоль три строки строго по шаблону:
    * `Имя: $name`
    * `Октава: ${octave.number}`
    * `MIDI: $midiNumber`

---

## Реализация решения (`WithExercise.kt`)

```kotlin
/**
 * Выводит подробную информацию о ноте в консоль, используя scope-функцию with.
 */
fun printNoteInfo(note: Note) {
    with(note) {
        // Контекст ноты доступен через this напрямую. 
        // Свойства name, octave и midiNumber берутся из переданного объекта note.
        println("Имя: $name")
        println("Октава: ${octave.number}")
        println("MIDI: $midiNumber")
    }
}
```

---

## Проверка работы (Самоконтроль)

Добавьте функцию запуска `runChapter11Exercise05()` в этот же файл для проведения тестов:

```kotlin
fun runChapter11Exercise05() {
    val note1 = Note(NoteName.C_SHARP, Octave.TWO_LINE_OCTAVE)
    val note2 = Note(NoteName.G_SHARP, Octave.GREAT_OCTAVE)
    val note3 = Note(NoteName.F_SHARP, Octave.CONTRA_OCTAVE)

    printNoteInfo(note1)
    printNoteInfo(note2)
    printNoteInfo(note3)
}
```

Для проверки раскомментируйте или добавьте вызов `runChapter11Exercise05()` в вашей функции `main()` в файле `src/main/kotlin/Main.kt`.

**Ожидаемый вывод в консоли:**
```text
Имя: C_SHARP
Октава: 5
MIDI: 73
Имя: G_SHARP
Октава: 2
MIDI: 44
Имя: F_SHARP
Октава: 1
MIDI: 30
```

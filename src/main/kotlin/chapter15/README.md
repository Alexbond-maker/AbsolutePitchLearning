# Глава 15. Классы данных и деструктуризация

## Что изучили

- **`data class`** — модификатор `data` перед объявлением класса
  автоматически генерирует `equals()`, `hashCode()`, `toString()`,
  `copy()` и `componentN()` на основе свойств, объявленных
  в первичном конструкторе.
- **`equals()` / `hashCode()`** — сравнение по значениям,
  а не по ссылкам. Обязательно для корректной работы объектов
  в качестве ключей в `Map` или элементов в `Set`.
- **`toString()`** — читаемое строковое представление объекта.
  При необходимости переопределяется вручную.
- **`copy()`** — создание копии объекта с заменой отдельных свойств
  через именованные аргументы; остальные свойства копируются как есть.
- **Деструктуризация** — `val (a, b) = obj` работает за счёт
  сгенерированных функций `component1()`, `component2()`, …
  Ненужные компоненты можно пропускать через `_`.

## Какие файлы изменили

- `model/Note.kt`
- `statistics/GameResult.kt`
- `statistics/Statistics.kt`
- `session/TrainingSession.kt`

## Структура пакетов (не менялась с 14-й главы)

Набор подпакетов и их назначение те же; изменился только номер
главы в корне пакета (`chapter14` → `chapter15`).


## Особенности реализации

### `Note` — data class

```kotlin
data class Note(val name: NoteName, val octave: Octave) {
    val midiNumber: Int = midiNumberOf(name, octave)
    // ...
    override fun toString(): String =
        "${name.displayName}${octave.number}"
}
```

## Особенности реализации

### `Note` — data class

```kotlin
data class Note(val name: NoteName, val octave: Octave) {
    val midiNumber: Int = midiNumberOf(name, octave)
    // ...
    override fun toString(): String =
        "${name.displayName}${octave.number}"
}
```
midiNumber объявлен в теле класса, а не в первичном конструкторе,
поэтому не участвует в автогенерации equals / hashCode /
copy / componentN — он вычисляется из name и octave.

toString() переопределён вручную — формат "C4" удобнее
стандартного "Note(name=C, octave=ONE_LINE_OCTAVE)".

Деструктуризация val (name, octave) = note берёт name и octave
в порядке их объявления в первичном конструкторе.
Пропуск ненужного компонента — val (_, nextOctave) = nextNote.

copy(octave = Octave.TWO_LINE_OCTAVE) — пример использования
сгенерированной функции copy().

GameResult
```kotlin
data class GameResult(val correct: Int, val wrong: Int) {
fun getAccuracy(): Double {
val total = correct + wrong
if (correct > 0) {
return correct * 100.0 / total
} else
return 0.0
}
}
```
В `TrainingSession` результат деструктурируется:

```kotlin
val (correct, wrong) = getResult()
```
`Statistics`
mistakesCounter: MutableMap<Note, Int> использует Note
в качестве ключа. Благодаря сгенерированным в Note
equals / hashCode одинаковые по значениям ноты
(например, Note(C, ONE_LINE_OCTAVE)) корректно схлопываются
в один ключ, и счётчик ошибок накапливается.

`topMistakes()` возвращает `List<Pair<Note, Int>>`.
`Pair` — тоже data-класс, поэтому пары удобно деструктурировать
прямо в forEach.

```kotlin
private val mistakesCounter =
mutableMapOf<Note, Int>()

fun topMistakes(limit: Int):
List<Pair<Note, Int>> = TODO()

fun getResult(): GameResult =
GameResult(correct, wrong)
```
TrainingSession
Использует деструктуризацию в двух местах:

```kotlin
val (correct, wrong) = getResult()
// GameResult

topMistakes(3).forEach { (note, count) -> TODO() }
// Pair<Note, Int>
```
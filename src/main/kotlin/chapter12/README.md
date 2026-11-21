### 2. `chapter12/README.md`

```markdown
# Глава 12 — Интерфейсы

## Что изучили

- `interface` как **контракт**: описывает *что* должен уметь класс, но не *как*.
- Наследование интерфейсов (`interface Question : Answerable, Describable`).
- Дефолтные реализации в интерфейсе (`override fun describeAnswer() = correctAnswer.toString()`).
- **Подтипы и надтипы**: подтип можно подставить туда, где ожидается надтип.
- «Маска» интерфейса: объект `NoteQuestion`, положенный в переменную типа `Question`, скрывает всё, что объявлено только в `NoteQuestion`.
- Умное приведение типов (`is`), безопасное (`as?`) и опасное (`as`).

## Что сделали

- **`Question`** — общий контракт вопроса (три члена: `correctAnswer`, `isCorrect`, `describeAnswer` с дефолтом).
- **`Answerable` + `Describable`** — разбили `Question` на два маленьких интерфейса (по принципу «одна ответственность»).
- **`NoteQuestion`** — реализация для нот.
- **`Generator`** — общий контракт «генератора вопросов» (`fun generate(): Question?`).
- **`NoteGenerator`** — реализация для нот (`object` → `class` с параметрами в конструкторе).
- **`TrainingSession`** переведён с конкретного `Exercise` на абстрактный `Question`.

## Ключевой результат

Базовый класс `Exercise(question: Note, answer: Note)` удалён.
Теперь `TrainingSession` работает **через интерфейсы** — и когда завтра появятся `IntervalQuestion` и `ChordQuestion`, игра их примет без единой правки в `TrainingSession`.
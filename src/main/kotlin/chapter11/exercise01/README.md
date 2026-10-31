# Упражнение 11.1. Scope-функция `apply` — Настройка синтезатора

**Глава:** 11 — Scope Functions (Функции области видимости)  
**Цель:** Научиться использовать функцию `apply` 
для инициализации и компактной настройки свойств объекта в одном блоке кода.

## Теория (`apply` "на пальцах")
Функция `apply` переводится как *«примени настройки»*. 
Она идеально подходит для случаев, когда вам нужно создать новый объект 
и сразу же заполнить или изменить его свойства (поля).

Главная фишка `apply` — внутри фигурных скобок вы находитесь в контексте самого объекта (`this`), 
поэтому можете писать имена свойств напрямую без использования префиксов `it.` или имени переменной. 
Функция **всегда возвращает сам объект** со всеми примененными изменениями.

---

## Задание

1. В папке вашего упражнения создайте файл `ApplyExercise.kt`.
2. Скопируйте в него вспомогательный класс конфигурации:
   ```kotlin
   class SynthConfig {
       var instrument: String = "Piano"
       var volume: Int = 80
       var reverbLevel: Int = 0
       var isMuted: Boolean = false
   }
   ```
3. Создайте функцию `configureSynth(): SynthConfig`, которая:
    * Создает экземпляр класса `SynthConfig`.
    * Сразу же вызывает у него блок `apply { ... }`.
    * Внутри блока изменяет стандартные настройки на следующие значения:
        * `instrument` на `"Electric Guitar"`
        * `volume` на `120`
        * `reverbLevel` на `50`
    * Возвращает настроенный объект наружу.

---

## Пример реализации шаблона кода

```kotlin
package com.alexander.chapter11.exercise01

class SynthConfig {
    var instrument: String = "Piano"
    var volume: Int = 80
    var reverbLevel: Int = 0
    var isMuted: Boolean = false
}

fun configureSynth(): SynthConfig {
    return SynthConfig().apply {
        instrument = "Electric Guitar"
        volume = 120
        reverbLevel = 50
        // Свойства настраиваются напрямую без 'it.' или 'config.'
    }
}
```

---

## Проверка работы (Самоконтроль)

Вызовите функцию инициализации в `Main.kt` и распечатайте измененные поля, чтобы убедиться, что конфигурация применилась успешно:

```kotlin
fun main() {
    val config = configureSynth()
    println("Инструмент: ${config.instrument}")
    println("Громкость: ${config.volume}")
    println("Эффект Reverb: ${config.reverbLevel}")
}
```

**Ожидаемый вывод в консоли:**
```text
Инструмент: Electric Guitar
Громкость: 120
Эффект Reverb: 50
```

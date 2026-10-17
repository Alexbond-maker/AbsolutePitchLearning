Упражнение 5.4. ChordType без списков
List<Int> мы пока не трогаем (это коллекции, они позже). Но ChordType — важный enum для будущего тренажёра. Сделаем его пока без списка, двумя отдельными свойствами:

Задача.

kotlin
enum class ChordType(
val firstInterval: Int,
val secondInterval: Int,
val displayName: String
) {
MAJOR(4, 3, "мажор"),
MINOR(3, 4, "минор")
}
Требования:

Создай файл ChordType.kt с этим кодом.

Добавь в companion object функцию fromIntervals(first: Int, second: Int): ChordType?, которая через when определяет тип:

4, 3 → MAJOR

3, 4 → MINOR

иначе → null

Проверь себя:

kotlin
println(ChordType.fromIntervals(4, 3))   // MAJOR
println(ChordType.fromIntervals(3, 4))   // MINOR
println(ChordType.fromIntervals(5, 5))   // null
Когда в главе про коллекции мы дойдём до List<Int>, ты легко переделаешь это в «правильную» версию со списком интервалов. Пока — два свойства.
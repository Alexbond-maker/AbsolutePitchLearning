package com.alexander.chapter07.experiments

fun runLambdaExperiment1(){
    println("runLambdaExperiment1()")
    val f = { x: Int -> x + 1 }
    val g = { x: Int -> x + 1 }

    println(f==g)   // false
    println(f===g)  // false

    val h = f
    println(h === f) // true
}

// Эксперимент 2. Лямбда внутри функции vs снаружи
val outside: (Int) -> Int = { it *2 }

fun runLambdaExperiment2(){
    val inside: (Int) -> Int = { it * 2 }
    println(outside === inside) // false, потому что это разные объекты
}

// Эксперимент 3. Лямбда захватывает переменную
var counter = 0
fun runLambdaExperiment3(){

    val increment = { counter++ }

    increment()
    increment()
    increment()

    println(counter) // 3
}

fun runLambdaExperiment4(){
    var f = { x: Int -> x + 1 }
    f = { x: Int -> x * 2 }     // Можно. Здесь переменной f присваивается ссылка на другую лямбду

    val g = { x: Int -> x * 2 }
    // g = { x: Int -> x * 3 } нельзя, потому что переменной g нельзя присвоить другую ссылку

}

// Эксперимент 5. Лямбда как параметр по умолчанию
fun runLambdaExperiment5(){
    println(greet("Александр"))                                 // Привет Александр!
    println(greet("Александр", {it.uppercase()}))     // Привет АЛЕКСАНДР!
    println(greet("Александр", {"<<$it>>"}))          // Привет <<Александр>>!
}

fun greet(name: String, formatter: (String) -> String = {it}): String{
    return "Привет ${formatter(name)}!"
}

// Каррирование

fun runLambdaExperiment6(){
    val double = multiplyCurried(2)
    val triple = multiplyCurried(3)
    val byTen = multiplyCurried(10)

    println(double(5))   // 10
    println(triple(5))   // 15
    println(byTen(5))    // 50

    val hello = greetCurried("Hello")
    val bye = greetCurried("Bye")

    println(hello("Александр"))
    println(bye("Александр"))
}
fun multiplyCurried(factor: Int): (Int) -> Int = {x -> x * factor}

fun greetCurried(greet: String): (String)-> String = { name -> "$greet $name" }

// Эксперимент 7. it во вложенных лямбдах
fun runLambdaExperiment7() {
    val list = listOf(1, 2, 3)
    val result = list.map { outer ->
        listOf(10, 20).map { inner ->
            outer * inner
        }
    }
    println(result) // [[10, 20], [20, 40], [30, 60]]
}

fun runLambdaExperiment8() {
    val numbers = listOf(1, 2, 3)
    val double = numbers.map{ it * 2 }
    val filtered = numbers.filter { it > 1 }
    val sorted = numbers.sortedDescending()

    println(double)
    println(filtered)
    println(sorted)
    println(numbers) // исходный список остался неизменным
}
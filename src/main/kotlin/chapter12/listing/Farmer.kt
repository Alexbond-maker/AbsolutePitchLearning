

class Farmer(val name: String) {
    fun greet(animal: FarmAnimal) {
        println("Доброе утро, ${animal.name}")
        // умное приведение типов
        if(animal is Chicken){
            println("Вижу, сегодня ты снесла ${animal.numberOfEggs} яиц!")
        }
        animal.speak()
    }

}
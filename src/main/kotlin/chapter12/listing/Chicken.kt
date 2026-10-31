

class Chicken(override val name: String, val numberOfEggs: Int = 0) : FarmAnimal {
    override fun speak() = println("Кудах!")
}
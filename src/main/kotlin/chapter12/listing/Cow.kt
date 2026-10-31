

class Cow(override val name: String) : FarmAnimal {
    override fun speak() = println("Му!")
}
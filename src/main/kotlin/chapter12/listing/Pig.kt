

class Pig(override val name: String, val excitementLevel: Int) : FarmAnimal{
    override fun speak(){
        repeat(excitementLevel){
            println("Хрю!")
        }
    }
}
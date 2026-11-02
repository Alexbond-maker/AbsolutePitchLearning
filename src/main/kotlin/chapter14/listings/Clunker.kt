package chapter14.listings

class Clunker(acceleration: Double) : Car(acceleration){
    override fun makeEngineSound() = println("Тыр-тыр-тыр")
}
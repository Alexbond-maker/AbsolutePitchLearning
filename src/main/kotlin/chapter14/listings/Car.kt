package chapter14.listings

open class Car(private val acceleration: Double = 1.0) {
    protected var speed = 0.0; private set
    protected open fun makeEngineSound() = println("Фррррр...")
    fun accelerate(){
        speed += acceleration
        makeEngineSound()
    }
}
package chapter12.model



interface Answerable {
    val correctAnswer: Note
    fun isCorrect(userAnswer: Note): Boolean
}


fun runChapter12Listing12() {
    val sue = Farmer("Сью")
    val henrietta = Chicken("Генриетта")
    val hamlet = Pig("Гамлет", 1)
    val dairyGodmother = Cow("Молочная кумушка")
    val snail = Snail("Улитка")

    snail.speak()

    sue.greet(henrietta)
    sue.greet(hamlet)
    sue.greet(dairyGodmother)
}
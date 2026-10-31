import chapter12.listing.Appetizer

interface KitchenService {

    fun prepareEntree(name: String): Entree?    // приготовить основное блюдо
    fun prepareAppetizer(name: String): Appetizer?  //  приготовить закуску
    fun prepareDessert(name: String): Dessert?  // приготовить десерт
    fun receiveCompliment(message: String)  // получить комплимент
}
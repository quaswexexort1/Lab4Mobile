//Обобщённый класс Pair<A, B> + конструктор + тустринг
data class Pair<A, B>(val first: A, val second: B) {
    override fun toString(): String = "Pair(first=$first, second=$second)"
}

//swap
fun <A, B> Pair<A, B>.swap(): Pair<B, A> = Pair(second, first)

fun main() {
    // Демонстрация
    val original = Pair("Hello", 42)
    println("Оригинал: $original")
    println("После свапа: ${original.swap()}")
}

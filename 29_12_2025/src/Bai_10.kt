fun Sum_Money(Price: Int, Quantity: Int): Int {
    return Price * Quantity
}

fun main(){
    val Price: Int = 50000
    val Quantity: Int = 56
    val result = Sum_Money(Price, Quantity)
    println(result)
}
fun main(){
    val Price = listOf(100, 200, 300, 400, 500)
    val Result = Price.map{ it * 1.1 }
    println("Giá sau khi tăng 10%: " + Result)
}
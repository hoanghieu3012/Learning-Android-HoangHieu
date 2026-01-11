fun handleList(list: List<Int>, action: (Int) -> Unit){
    list.forEach{
        action(it)
    }
}
fun main(){
    val list: List<Int> = listOf(1,2,3,4,5,6,7,8,9,10)
    handleList(list) {
        println(it)
    }
    println("\nBình phương:")
    handleList(list) {
        println(it * it)
    }
}
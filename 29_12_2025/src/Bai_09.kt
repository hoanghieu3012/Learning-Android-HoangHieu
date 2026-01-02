fun main (){
    var Score = listOf(8, 5, 2, 9, 7, 1, 4, 3, 6)
    val result = Score
        .filter { it >= 5 }
        .map { it * 2 }
        .sum()
    println(result)
}
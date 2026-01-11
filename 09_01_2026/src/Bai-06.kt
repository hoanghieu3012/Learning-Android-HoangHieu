data class Students1(
    val id: Int,
    val name: String,
    var score: Int
)
fun main(){
    print("Nhập id: ")
    val id = readLine()?.toIntOrNull() ?: 0
    print("Nhập name: ")
    val name = readLine() ?: ""
    print("Nhập điểm: ")
    val score = readLine()?.toIntOrNull() ?: 0

    val result = Students1(id, name, score)
    with(result){
        println("\n********************")
        println("ID: " + result.id)
        println("Name: " + result.name)
        println("Score: " + result.score)
    }
}


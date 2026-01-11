data class Students(
    val name: String
)
fun main(){
    val StudentsList: List<Students> =listOf(
        Students ("Hieu"),
        Students ("Hung"),
        Students ("Thuan"),
        Students ("Nam"),
        Students ("Thanh"),
        Students ("Duong")
    )
    StudentsList.also {
        println("Số lượng sinh viên: " + it.size)
    }.forEach {
        println(it.name)
    }
}
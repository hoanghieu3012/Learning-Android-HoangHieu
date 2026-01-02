data class Users(
    val name: String,
)

fun main(){
    val users1: List<Users> = listOf(
        Users("Hiếu"),
        Users("Hùng"),
        Users("Thuận"),
        Users("Tài"),
        Users("Quân"),
        Users("Phú"),
        Users("Thanh"),
    )
    for (user in users1){
        println("User: " + user.name)
    }
}
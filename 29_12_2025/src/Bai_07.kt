data class User(
    val name: String,
    val Status: Boolean,
)
fun main(){
    val user: List<User> = listOf(
        User("Hiếu", true),
        User("Hùng", false),
        User("Thuận", true),
        User("Tài",true),
        User("Quân", false),
        User("Phú", true),
        User("Thanh", false),
    )
    val Status_True = user.filter { it.Status == true }
    for (user in Status_True) {
        println(user.name)
    }
}
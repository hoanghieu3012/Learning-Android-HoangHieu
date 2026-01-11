fun checkUsername(username: String?){
    username?.let {
        println(it.length)
    } ?: println("Username_Empty")
}

fun main(){
    checkUsername("Hieu")
}
fun main(){
    val Name = listOf<String?>("hieu", null, "thang", null, "khanh", "an", "a")
    Name.forEach {
        if (it != null && it.length > 2) {
            println(it.uppercase())
        }
    }
}
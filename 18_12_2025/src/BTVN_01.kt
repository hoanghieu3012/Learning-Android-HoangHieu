fun main(){
    var age: Int = 16
    val result = if (age < 12) {
        "Trẻ em"
    } else if (age > 11 && age < 18) {
        "Thiếu nên"
    } else {
        "Người lớn"
    }
    println(result)
}
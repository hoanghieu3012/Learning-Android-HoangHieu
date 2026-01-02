fun main(){
    val students = mapOf<String, Int>(
        "Hieu" to 5,
        "Hung" to 10,
        "Thuan" to 1,
        "Tai" to 8,
        "Thanh" to 2,
        "Phu" to 3,
        "Quan" to 0,
    )

    for ((name, students) in students) {
        if (students >= 5){
            println("$name: $students")
        }

    }
}
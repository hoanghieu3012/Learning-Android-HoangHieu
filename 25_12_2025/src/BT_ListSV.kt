data class students(
    val id: Int,
    val name:String,
    val score:Int
)

fun main(){
    val students: List<students> = listOf(
        students(1,"Hieu", 6),
        students(2,"Tai", 5),
        students(3,"Hung", 8),
        students(4,"Thuan", 5),
        students(5,"Quan", 9),
        students(6,"Phu", 10),
        students(7,"Thanh", 5
        ),
    )

//    Bài 1:
//    a. Lấy danh sách tất cả sinh viên
    println("Danh sách tất cả sinh viên: ")
    students.forEach {println(it)}

//    b. Lấy danh sách tên sinh viên
    val names = students.map { it.name }
    println("Danh sách tên sinh viên: " + names)

//    c. Lọc sinh viên có score >= 5
    val result1 = students.filter { it.score >= 5 }
    println("Sinh viên có điểm >= 5: " + result1)

//    Bài 2:
    val result2 = students.any { it.score < 5 }
    if (result2 == true){
        println("Có sinh viên rớt!")
    } else {
        println("Không có sinh viên nào rớt!")
    }

//    Bài 3:
    val result3 = students.all { it.score >= 5 }
    if (result3 == true){
        println("Tất cả sinh viên đều đậu!")
    } else {
        println("Có sinh viên không đậu!")
    }

//    Bài 4:
    val result4 = students.find { it.id == 2 }
    println("Sinh viên có id = 2: " + result4)









}
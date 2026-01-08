enum class StudentListStatus(val messager: String) {
    STUDENT_LIST_EMPTY("Không có dữ liệu"),
    STUDENT_LIST_SUCCESS("Có dữ liệu")
}

data class Students1(
    val id: Int,
    val name: String
)

fun main(){
    val StudentsList: List<Students1> =listOf(
        Students1 (111, "Hieu"),
        Students1 (222, "Hung"),
        Students1 (333, "Thuan"),
        Students1 (444, "Nam"),
        Students1 (555, "Thanh"),
        Students1 (666, "Duong"),
    )
    val n = StudentsList.size
    val Status = if (n == 0){
        StudentListStatus.STUDENT_LIST_EMPTY
    } else {
        StudentListStatus.STUDENT_LIST_SUCCESS
    }
    val messager = when (Status) {
        StudentListStatus.STUDENT_LIST_EMPTY -> StudentListStatus.STUDENT_LIST_EMPTY.messager
        StudentListStatus.STUDENT_LIST_SUCCESS -> StudentListStatus.STUDENT_LIST_SUCCESS.messager
    }

    if (Status == StudentListStatus.STUDENT_LIST_SUCCESS) {
        println(messager)
        StudentsList.forEach {
            println("******************************")
            println("ID: " + it.id)
            println("Name: " + it.name)
        }
    } else {
        println(messager)
    }
}
enum class SubjectListStatus(val messager: String) {
    Subject_LIST_EMPTY("Không có dữ liệu"),
    Subject_LIST_SUCCESS("Có dữ liệu")
}

data class Subject(
    val courseCode: String,
    val courseName: String,
)

fun main(){
    val SubjectList: List<Subject> =listOf(
        Subject ("NTHH111", "Toán"),
        Subject ("NTHH222", "Văn"),
        Subject ("NTHH333", "Tiếng Anh"),
        Subject ("NTHH444", "Sửa"),
        Subject ("NTHH555", "Địa"),
        Subject ("NTHH666", "Hóa"),
    )
    val n = SubjectList.size
    val Status = if (n == 0){
        SubjectListStatus.Subject_LIST_EMPTY
    } else {
        SubjectListStatus.Subject_LIST_SUCCESS
    }
    val messager = when (Status) {
        SubjectListStatus.Subject_LIST_EMPTY -> SubjectListStatus.Subject_LIST_EMPTY.messager
        SubjectListStatus.Subject_LIST_SUCCESS -> SubjectListStatus.Subject_LIST_SUCCESS.messager
    }

    if (Status == SubjectListStatus.Subject_LIST_SUCCESS) {
        println(messager)
        SubjectList.forEach {
            println("******************************")
            println("ID môn học: " + it.courseCode)
            println("Tên môn học: " + it.courseName)
        }
    } else {
        println(messager)
    }
}
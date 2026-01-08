enum class SearchStudents(val messager: String) {
    DETALL_FOUND("\nTìm thấy sinh viên"),
    DETALL_NOT_FOUND("Không tìm thấy sinh viên!")
}
fun SearchListStudents(Search_ID: Int?, ListStudents: List<Students2>): SearchStudents {
    ListStudents.forEach {
        if (it.id == Search_ID) {
            return SearchStudents.DETALL_FOUND
        }
    }
    return SearchStudents.DETALL_NOT_FOUND
}
data class Students2(
    val id: Int,
    val name: String
)
fun main(){
    val StudentsList: List<Students2> =listOf(
        Students2 (111, "Hieu"),
        Students2 (222, "Hung"),
        Students2 (333, "Thuan"),
        Students2 (444, "Nam"),
        Students2 (555, "Thanh"),
        Students2 (666, "Duong"),
    )
    print("ID cần tìm: ")
    val Search_ID: Int = readLine()?.trim()?.toIntOrNull() ?: 0
    val messager = when (SearchListStudents(Search_ID, StudentsList)) {
        SearchStudents.DETALL_FOUND -> SearchStudents.DETALL_FOUND.messager
        SearchStudents.DETALL_NOT_FOUND -> SearchStudents.DETALL_NOT_FOUND.messager
    }
    if (SearchListStudents(Search_ID, StudentsList) == SearchStudents.DETALL_FOUND){
        println(messager)
        StudentsList.forEach {
            if (it.id == Search_ID){
                println("ID: " + it.id)
                println("Name: " + it.name)
            }
        }
    } else {
        println(messager)
    }

}


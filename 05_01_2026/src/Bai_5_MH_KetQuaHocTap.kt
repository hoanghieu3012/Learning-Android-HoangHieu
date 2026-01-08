enum class StatusStudents(val message: String) {
    RESULT_PASS("PASS"),
    RESULT_FAIL("FAIL"),
    RESULT_INVALID("INVALID")
}

fun checkStudents(score: Int?): StatusStudents{
    if (score == null || score < 0 || score > 10) {
        return StatusStudents.RESULT_INVALID
    }
    if (score >=5) {
        return StatusStudents.RESULT_PASS
    }
    return StatusStudents.RESULT_FAIL
}

fun main(){
    print("Nhập điểm: ")
    val Score = readLine()?.trim()?.toIntOrNull() ?: -1
    val message = when (checkStudents(Score)) {
        StatusStudents.RESULT_PASS -> StatusStudents.RESULT_PASS.message
        StatusStudents.RESULT_FAIL -> StatusStudents.RESULT_FAIL.message
        StatusStudents.RESULT_INVALID -> StatusStudents.RESULT_INVALID.message
    }
    print(message)
}




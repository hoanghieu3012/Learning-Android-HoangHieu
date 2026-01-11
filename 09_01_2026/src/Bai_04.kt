enum class Status(val message: String){
    INVALID("Dữ liệu rỗng"),
    PASS("Qua môn"),
    FAIL("Rớt"),
}
fun result(score: Double?, onResult: (Status) -> Unit){
    score?.run {
        if(score >= 5){
            onResult(Status.PASS)
        } else {
            onResult(Status.FAIL)
        }
    } ?: onResult(Status.INVALID)
}

fun main(){
    result(10.0){   status ->
        println(status.message)
    }
}
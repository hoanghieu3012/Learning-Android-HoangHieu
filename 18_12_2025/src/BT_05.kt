fun main(){
    var phone: String? = "0358790411"
    val length = phone?.length ?: 0
    println(if(length >= 10) "Số hợp lệ" else "Số không hợp lệ")

}

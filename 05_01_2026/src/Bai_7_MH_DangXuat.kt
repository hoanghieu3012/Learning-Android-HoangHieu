enum class StatusLogout(val message: String){
    LOGOUT_SUCCESS("Đăng xuất thành công"),
    LOGOUT_CANCELLED("Đăng xuất đã bị hủy"),
}

fun checkLogout(Logout: String?): StatusLogout {
    if (Logout == "Yes"){
        return StatusLogout.LOGOUT_SUCCESS
    }
    return StatusLogout.LOGOUT_CANCELLED
}

fun main(){
    println("Nhập Yes để đăng xuất\nNhập No để hủy đăng xuất")
    val result = readLine()?.trim()

    val message = when (checkLogout(result)) {
        StatusLogout.LOGOUT_SUCCESS -> StatusLogout.LOGOUT_SUCCESS.message
        StatusLogout.LOGOUT_CANCELLED -> StatusLogout.LOGOUT_CANCELLED.message
    }
    println(message)
}



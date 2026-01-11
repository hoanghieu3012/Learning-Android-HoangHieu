enum class StatusLogin(val message: String) {
    LOGIN_EMPTY("Dữ liệu rỗng"),
    LOGIN_SUCCESS("Đăng nhập thành công"),
    LOGIN_ERROR("Lỗi không xác định")
}
fun login(username: String?, password: String?, onResult: (StatusLogin) -> Unit){
    username?.let{ user ->
        password?.let{ pass ->
            val status = when {
                user.isEmpty() || password.isEmpty() -> StatusLogin.LOGIN_EMPTY
                user == "admin" && pass == "123" -> StatusLogin.LOGIN_SUCCESS
                else -> StatusLogin.LOGIN_ERROR
            }
            onResult(status)
            return
        }
    }
    onResult(StatusLogin.LOGIN_EMPTY)
}
fun main(){
    login(null, "123"){  status ->
        println(status.message)
    }
}
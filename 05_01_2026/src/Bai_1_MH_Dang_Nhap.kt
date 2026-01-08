enum class StatusLogin (val message: String) {
    LOGIN_EMPTY("Chưa nhập thông tin!"),
    LOGIN_ERROR("Đăng nhập thất bại!"),
    LOGIN_SUCCESS("Đăng nhập thành công")
}

fun checkLogin(name:String?, passwork:String?):StatusLogin{
    val username = "HoangHieu"
    val pass = "123456"
    if (name.isNullOrBlank() || passwork.isNullOrBlank()){
        return StatusLogin.LOGIN_EMPTY
    }
    if (username != name || pass != passwork){
        return StatusLogin.LOGIN_ERROR
    }
    return StatusLogin.LOGIN_SUCCESS
}

fun main(){
    print("UserName: ")
    val name = readLine()?.trim()
    print("Passwork: ")
    val passwork = readLine()?.trim()

    val message = when (checkLogin(name, passwork)) {
        StatusLogin.LOGIN_EMPTY -> StatusLogin.LOGIN_EMPTY.message
        StatusLogin.LOGIN_ERROR -> StatusLogin.LOGIN_ERROR.message
        StatusLogin.LOGIN_SUCCESS -> StatusLogin.LOGIN_SUCCESS.message
    }
    println(message)
}

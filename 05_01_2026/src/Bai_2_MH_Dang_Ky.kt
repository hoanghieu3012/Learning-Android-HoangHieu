enum class StatusRegister(val messager: String) {
    INVALID_INPUT("Chưa nhập đầy đủ thông tin!"),
    EMAIL_EXISTS("Email đã tồn tại!"),
    PASSWORD_NOT_MATCH("ConfirmpPassword khác Password!"),
    SUCCESS("Đăng ký thành công")
}

fun checkRegister(email: String?, password: String?, confirmpassword: String?): StatusRegister {
    if (email.isNullOrBlank() || password.isNullOrBlank() || confirmpassword.isNullOrBlank()) {
        return StatusRegister.INVALID_INPUT
    }
    if (password != confirmpassword) {
        return StatusRegister.PASSWORD_NOT_MATCH
    }
    if (email == "a@gmail.com" || email == "b@gmail.com") {
        return StatusRegister.EMAIL_EXISTS
    }
    return StatusRegister.SUCCESS
}

fun main(){
    print("Email: ")
    val email = readLine()?.trim()
    print("Password: ")
    val password = readLine()?.trim()
    print("ConfirmPassword: ")
    val confirmPassword = readLine()?.trim()

    val message = when (checkRegister(email, password, confirmPassword)) {
        StatusRegister.INVALID_INPUT -> StatusRegister.INVALID_INPUT.messager
        StatusRegister.EMAIL_EXISTS -> StatusRegister.EMAIL_EXISTS.messager
        StatusRegister.PASSWORD_NOT_MATCH -> StatusRegister.PASSWORD_NOT_MATCH.messager
        StatusRegister.SUCCESS -> StatusRegister.SUCCESS.messager
    }
    println(message)
}
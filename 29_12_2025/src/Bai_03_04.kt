fun checkLogin(name: String?, passwork: String?): String {
    val Username = "HoangHieu"
    val passwork1 = "123456"
    if (name == null || name == "") {
        return "UsernameNull"
    }
    if (passwork == null || passwork == "") {
        return "PasswordNull"
    }
    if (name != Username && passwork != passwork1 ) {
        return "ErrorAccount"
    }
    if (name != Username) {
        return "ErrorUsername"
    }
    if (passwork1 != passwork) {
        return "ErrorPasswork"
    }
    return "Success"
}

fun main(){
    val Status = checkLogin("HoangHieu", "123456")

    when(Status){
        "UsernameNull"  -> println("Chưa nhập tên")
        "PasswordNull"  -> println("Chưa nhập mật khẩu")
        "ErrorUsername" -> println("Sai tên đăng nhập")
        "ErrorPasswork" -> println("Sai mật khẩu")
        "ErrorAccount"  -> println("Sai tài khoảng")
        "Success"       -> println("Đăng nhập thành công")

    }
}
enum class Search (val messager: String){
    EMPTY_KEYWORD("Không có dữ liệu!"),
    FOUND("Tìm kiếm thành công"),
    NOT_FOUND("Không tìm thấy")
}
fun checkSearch(Keyword: String?, list: List<String>): Search {
    Keyword?.let {
        if(it.isBlank()){
            return Search.EMPTY_KEYWORD
        } else if(list.any{ Key -> Key == it }){
            return Search.FOUND
        } else {
            return Search.NOT_FOUND
        }
    } ?: return Search.EMPTY_KEYWORD
}
fun main(){
    val list: List<String> = listOf(
        "Hieu",
        "Hung",
        "Thuan",
        "Tai",
        "Thanh",
        "Phu",
        "Quan"
    )
    print("Nhap keyword: ")
    val keyword = readLine()

    val result = checkSearch(keyword, list)
    println(result.messager)
}
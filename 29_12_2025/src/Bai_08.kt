fun main(){
    var Score = 8.5
    when{
        Score >= 8 && Score <= 10 -> println("Giỏi")
        Score >= 6 && Score < 8 -> println("Khá")
        Score >= 5 && Score < 6 ->  println("Trung Bình")
        Score < 5 && Score >= 0 -> println("Yếu")
        else -> println("Điểm không hợp lệ!!!")
    }
}
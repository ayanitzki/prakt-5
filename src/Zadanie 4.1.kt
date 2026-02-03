fun main(){
    try {
        var x:Int
        println("Введите число x")
        x = readln()!!.toInt()
        when{
            (x <= 5) -> x = (x * x) + (15 * x)
            ((x > 5) and (x <= 8)) -> x = x - 25
            (x > 8) -> x = (x + 3) / 10
        }
        println("Ответ: $x")
    }catch (e:NumberFormatException) {
        println("Вводите только числа")
    }
}
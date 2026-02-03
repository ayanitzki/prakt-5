fun main() {
    try {
    var num: Int
    println("Введите число от 0 до 9")
    num = readln()!!.toInt()
    when(num){
        0 -> println("Ноль")
        1 -> println("Один")
        2 -> println("Два")
        3 -> println("Три")
        4 -> println("Четыре")
        5 -> println("Пять")
        6 -> println("Шесть")
        7 -> println("Семь")
        8 -> println("Восемь")
        9 -> println("Девять")
        else -> println("Числа вне диапазона!")
        }
    }catch (e:NumberFormatException){
        println("Вводите только числа")
    }
}
fun main(){
    try {
    var age:Int
    println("Введите возраст")
    age = readln()!!.toInt()

    when(age){
        in 0..2 -> println("Младенец")
        in 3 .. 12 -> println("Ребёнок")
        in 13 .. 19 -> println("Подросток")
        in 20..60 -> println("Взрослый")
        in 61..100 -> println("Старый")
    }
    }catch (e:NumberFormatException){
        println("Вводите только числа")
    }
}
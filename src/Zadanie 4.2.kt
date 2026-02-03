fun main(){
    try {
        var a:Int
        println("Введите первое число")
        a = readln()!!.toInt()

        var b:Int
        println("Введите второе число")
        b = readln()!!.toInt()

        if ((a >= 10) and (a <= 99)){
            println("Число $a двузначное")
        }
        else{
            println("Число $a недвузначное")
        }
        if ((b >= 0) and (b <= 9)){
            println("Число $b однозначное")
        }
        else{
            println("Число $b неоднозначное")
        }
    }catch (e:NumberFormatException) {
        println("Вводите только числа")
    }
}
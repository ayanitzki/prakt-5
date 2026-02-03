fun main(){
    try {
        var a:Double
        println("Введите первое число")
        a = readln()!!.toDouble()

        var b:Double
        println("Введите второе число")
        b = readln()!!.toDouble()

        if(a > b){
            println(a + 1)
        }
        else{
            if(b > a){
                println(b + 1)
            }
            else{
                if(a == b){
                    println(a * a * a)
                }
            }
        }
    }
    catch (e:NumberFormatException){
        println("Вводите только числа")
    }
}
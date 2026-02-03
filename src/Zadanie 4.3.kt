fun main(){
    try {
        var p:Double
        println("Сколько человек получили 5")
        p = readln()!!.toDouble()
        if(p < 0){
            println("Нельзя вводить отрицательные числа")
            return
        }
        var ch:Double
        println("Сколько человек получили 4")
        ch = readln()!!.toDouble()
        if(ch < 0){
            println("Нельзя вводить отрицательные числа")
            return
        }
        var tr:Double
        println("Сколько человек получили 3")
        tr = readln()!!.toDouble()
        if(tr < 0){
            println("Нельзя вводить отрицательные числа")
            return
        }
        var dv:Double
        println("Сколько человек получили 2")
        dv = readln()!!.toDouble()
        if(dv < 0){
            println("Нельзя вводить отрицательные числа")
            return
        }

        var sr:Double
        sr = (p * 5 + ch * 4 + tr * 3 + dv * 2) / (p + ch + tr + dv)
        println("Средний балл: $sr")

        if (sr > 4){
            println("$p учеников получили оценку выше среднего балла")
        }
        else if (sr > 3){
            println("${p + ch} учеников получили оценку выше среднего балла")
        }
        else if(sr > 2){
            println("${p + ch + tr} учеников получили оценку выше среднего балла")
        }
    }catch (e:NumberFormatException) {
        println("Вводите только числа")
    }
}
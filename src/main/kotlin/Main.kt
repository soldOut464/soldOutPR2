fun main() {
    print("Какое задание запустить? (1/2) ")
    val task = readln()
    when (task) {
        "1" -> task1()
        "2" -> task2()
        else -> println("Введите номер задания!")
    }
}
fun task1(){
    agoToText(75600)
}
fun agoToText(Seconds:Int) {
    val isHours = if(Seconds <= 60 * 60 - 1) false else true
    when (Seconds) {
        in 0..59 -> println("Был(а) только что")
        in 60..60 * 60 - 1 ->  TimeHours(Seconds, isHours)
        in 60 * 60..24 * 60* 60 - 1 -> TimeHours(Seconds, isHours)
        in 24 * 60 * 60..24 * 60 * 60 * 2 - 1 -> println("Был(а) вчера")
        in 24 * 60 * 60 * 2..24 * 60 * 60 * 3 - 1 -> println("Был(а) позавчера")
        else -> println("Был(а) давно")
    }
}
fun TimeHours(Seconds:Int, isHours:Boolean) {
    val time:Int
    val messageResult:String
    if (isHours) {
        time = Seconds / 60 / 60
        if (time == 1 || time == 21) messageResult = "час"
        else if (time < 5 || time > 21) messageResult = "часа"
        else messageResult = "часов"
    }
    else {
        time = Seconds / 60
        if (time % 10 == 1 && time != 11) messageResult = "минуту"
        else if (time % 10 < 5 && time % 10 != 0 && time != 15) messageResult = "минуты"
        else messageResult = "минут"
    }
    println("Был(а) $time $messageResult назад")
}
fun task2() {
    val comission:Int
    val comissionRate:Double
    var monthMax = 600000
    var sumMax = 150000
    val previousSum:Int

    print("Введите тип карты/счёта (по умолчанию VKPay) (VKPay/Mastercard/Maestro/Visa/Мир): ")
    var cardType = readln()
    if (cardType == "") cardType = "VKPay"
    print("Введите сумму предыдущих переводов за этот месяц: ")

    previousSum = readln().toInt()
    print("Введите сумму перевода: ")
    val sum = readln().toInt()

    when(cardType.lowercase()){
        "vkpay" -> {
            comission = 0
            comissionRate = 0.0
            monthMax = 40000
            sumMax = 15000
            maxCheck(sum, previousSum, sumMax, monthMax, comission, comissionRate, cardType)
        }
        "mastercard", "maestro" -> if (sum >= 75000) {
            comission = 20
            comissionRate = 0.006
            maxCheck(sum, previousSum, sumMax, monthMax, comission, comissionRate, cardType)
        }
        "visa", "мир" -> {
            comission = 35
            comissionRate = 0.0075
            maxCheck(sum, previousSum, sumMax, monthMax, comission, comissionRate, cardType)
        }
        else -> println("Ошибка! Неизвестный счёт!")
    }
}


fun maxCheck(sum:Int, previousSum:Int, sumMax:Int, monthMax:Int, comission:Int, comissionRate:Double, cardType:String){
    if (previousSum + sum < monthMax){
        if(sum < sumMax){
            println("Перевод по счёту $cardType на сумму $sum. Комиссия составляет: ${calculations(comission, comissionRate, sum)}")
        }
        else println("Невозможно произвести перевод: Сумма перевода превышает максимальную сумму перевода за раз!")
    }
    else println("Невозможно произвести перевод: Сумма переводов за месяц превысила максимальную сумму перевода!")
}

fun calculations(comission:Int, comissionRate:Double, sum:Int): Double{
    val resultSum = sum + comission + sum * comissionRate
    return resultSum
}
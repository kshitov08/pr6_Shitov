import java.lang.NumberFormatException
fun main()
{
    try {
        var num: Int
        var ed: Int
        var sot: Int
        ed = 0
        println("Введите число: ")
        num = readln()!!.toInt()
        if (num > 999 || num < 100)
        {
            println("Число не трехзначное!!!")
            return
        }
        else
        {
            ed = num % 10
            sot = num / 100
            when
            {
                (ed == sot) -> println("Первая и последняя цыфры одиннаковы")
                (ed != sot) -> println("Первая и последняя цыфры различны")
            }
        }
    }catch (e:NumberFormatException){
        println("Ошибка, неверный формат числа")
    }
}
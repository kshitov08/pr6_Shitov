import java.lang.NumberFormatException
fun main()
{
    try {
        var a: Double
        println("Введите длину стороны a")
        a = readln()!!.toDouble()
        var b: Double
        println("Введите длину стороны b")
        b = readln()!!.toDouble()
        var c: Double
        println("Введите длину стороны c")
        c = readln()!!.toDouble()
        var d: Double
        println("Введите длину стороны d")
        d = readln()!!.toDouble()
        when
        {
            (a > c && b > d) -> println("Можно один конверт вложить в другой")
            (b > c && a > d) -> println("Можно один конверт вложить в другой")
            (c > a && d > b) -> println("Можно один конверт вложить в другой")
            (d > a && c > b) -> println("Можно один конверт вложить в другой")
            else -> println("Нельзя один конверт вложить в другой")
        }
    }catch (e:NumberFormatException){
        println("Ошибка, неверный формат числа")
    }
}
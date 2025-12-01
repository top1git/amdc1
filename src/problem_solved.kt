/*// 18 Convert to Uppercase
fun main() {
    val text = "hello world"
    val upper = text.uppercase()
    println(upper)
}*/

//20 count vowela
/*
fun main() {
    val text = "I love him"
    val vowels = "aeiouAEIOU"

    var count = 0
    for(ch in text){
        if(ch in vowels){
            count++
        }

    }
    println(count)
}
*/

fun main() {
    val year = readln().toInt()

    if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
        println("$year is a leap year")
    } else {
        println("$year is not a leap year")
    }
}

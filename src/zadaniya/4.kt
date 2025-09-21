package zadaniya
fun main() {
    print("введите 1 символ: ")
    val sym = readln()[0]
    when{
        sym in '0'..'9' -> println("Это цифра")
        sym in 'a' ..'z' -> println("Это буква")
        sym ==' ' -> println("Это пробел")
        else -> println("Это спецсимвол")
    }
}

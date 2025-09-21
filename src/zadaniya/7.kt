package zadaniya
fun main() {
    print("Введите ваше имя: ")
    val name=readln().toString()
    print("Введите ваш возраст: ")
    val age=readln().toInt()
    print("Введите ваш любимый цвет: ")
    val color=readln().toString()
    println("Привет, ${name}! Тебе ${age} год, и ты любишь ${color} цвет.")
}

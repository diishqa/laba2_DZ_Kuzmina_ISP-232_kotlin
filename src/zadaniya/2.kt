package zadaniya
fun main() {
    print("Введите ваш возраст: ")
    val age=readln().toInt()
    if (age<12){
        println("Вы ребенок")
    }
    else if (12<=age && age<=17){
        println("Вы подросток")

    }
    else if (age>17){
        println("Вы взрослый")
    }
}

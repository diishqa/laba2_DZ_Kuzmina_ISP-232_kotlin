package zadaniya
fun main(){
    print("Введите число от 1 до 100: ")
    val chislo=readln().toInt()
    if (chislo in 10 ..50){
        println("входит")
    }
    else {
        println("не входит")
    }
}

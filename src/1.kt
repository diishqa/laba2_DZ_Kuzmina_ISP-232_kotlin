package zadaniya
fun main(){
    print("Введите ваш уровень: ")
    val level=readln().toInt()
    if (level<10){
        println("Новичек! Вы получаете +10HP")
    }
    else if (10<=level && level<50){
        println("Опытный! Вы получаете +30HP")

    }
    else if (level>=50){
        println("Легенда! Вы получаете +100HP")
    }


}



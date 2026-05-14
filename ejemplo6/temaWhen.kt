fun main(parametro: Array<String>){
    println("Ingresa coordenada x del punto:")
    val x = readln().toInt()
    println("Ingresa coordenada y del punto:")
    val y = readln().toInt()
    when{
        x > 0 && y > 0 -> println("Primer cuadrante")
        x < 0 && y > 0 -> println("Segundo cuadrante")
        x> 0 && y > 0 -> println("Primer cuadrante")
        x> 0 && y > 0 -> println("Primer cuadrante")
        else -> println ("el punto se e cuentra e el eje")
    }

}
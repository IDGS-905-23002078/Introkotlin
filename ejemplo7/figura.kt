import kotlin.math.PI

fun areaCuadrado(lado: Double): Double {
    return lado * lado
}

fun areaRectangulo(base: Double, altura: Double): Double {
    return base * altura
}

fun areaTriangulo(base: Double, altura: Double): Double {
    return (base * altura) / 2
}

fun areaCirculo(radio: Double): Double {
    return PI * radio * radio
}

fun main() {

    var opcion: Int

    do {
        println("\n----- MENÚ DE ÁREAS -----")
        println("1. Área del cuadrado")
        println("2. Área del rectángulo")
        println("3. Área del triángulo")
        println("4. Área del círculo")
        println("5. Salir")
        print("Elige una opción: ")
        opcion = readln().toInt()

        when (opcion) {

            1 -> {
                print("Ingresa el lado del cuadrado: ")
                val lado = readln().toDouble()
                println("El área del cuadrado es: ${areaCuadrado(lado)}")
            }

            2 -> {
                print("Ingresa la base del rectángulo: ")
                val base = readln().toDouble()

                print("Ingresa la altura del rectángulo: ")
                val altura = readln().toDouble()

                println("El área del rectángulo es: ${areaRectangulo(base, altura)}")
            }

            3 -> {
                print("Ingresa la base del triángulo: ")
                val base = readln().toDouble()

                print("Ingresa la altura del triángulo: ")
                val altura = readln().toDouble()

                println("El área del triángulo es: ${areaTriangulo(base, altura)}")
            }

            4 -> {
                print("Ingresa el radio del círculo: ")
                val radio = readln().toDouble()

                println("El área del círculo es: ${areaCirculo(radio)}")
            }

            5 -> {
                println("Programa finalizado")
            }

            else -> {
                println("Opción no válida")
            }
        }

    } while (opcion != 5)
}
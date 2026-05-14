import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)
    
    // 1. Definición de las matrices (3x3)
    val matriz1 = Array(3) { IntArray(3) }
    val matriz2 = Array(3) { IntArray(3) }
    val resultado = Array(3) { IntArray(3) }

    println(" Ingreso de datos: Matriz 1")
    for (i in 0..2) {
        for (j in 0..2) {
            print("Elemento [$i][$j]: ")
            matriz1[i][j] = sc.nextInt()
        }
    }

    println("\nIngreso de datos: Matriz 2")
    for (i in 0..2) {
        for (j in 0..2) {
            print("Elemento [$i][$j]: ")
            matriz2[i][j] = sc.nextInt()
        }
    }

    for (i in 0..2) {
        for (j in 0..2) {
            resultado[i][j] = matriz1[i][j] + matriz2[i][j]
        }
    }

    println("\nEl resultado de la suma de matrizes es : ")
    for (i in 0..2) {
        for (j in 0..2) {
            print("${resultado[i][j]} ")
        }
    }
}
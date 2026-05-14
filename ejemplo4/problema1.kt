fun main() {
    var diametro: Double
    
    do {
        print("Ingresa el diámetro de la tubería : ")
        diametro = readln()?.toDoubleOrNull() ?: 0.0
        
        if (diametro <= 0) {
            println("Valor no válido. Intenta de nuevo")
        }
    } while (diametro <= 0)

    println("Diámetro ingresado: $diametro")
}
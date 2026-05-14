fun main(){
    var claveCorec = "123M"
    var intentos = 0
    var acceso= false

    wile( intentos < 3 && !acceso){
        print("Igresa  Cotrasenia")
        var entrada = readln()

        if (entrada == claveCorec){
            pritln(Acceso a coteido)
            acceso = true
        }else{
            intentos++
            println("clave incorrecta. Intetos $intetos de 3.")
        }
    }
    if (acceso){
        println("CONTROLADOR PLC BLOQUEADO tras 3 intentos fallidos.")
    }
}
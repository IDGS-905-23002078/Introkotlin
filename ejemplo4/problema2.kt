fun main(){
    var carga = 0
    var minutos =0
     println(" Cargando Carga actual: $carga%")


       while (carga < 100){
        minutos++
        carga +=15

        if (carga >100){carga =100}

        println("Minuto $minutos% : la carga es $carga%")
       }
       println("carga completa en $minutos% minutos")
}
package ZooMarino

fun main() {
    println("     Bienvenido al Zoo Marino \n")

    // Ejemplo con tanque rectangular
    val tanque1 = Tanque(largo = 120, ancho = 50, alto = 60)
    tanque1.imprimirInfo()

    // Modificar el volumen
    tanque1.volumen = 500
    println("\nDespués de ajustar a 500 L:")
    tanque1.imprimirInfo()

    println("------------------------------------------------")

    // Ejemplo con tanque cilíndrico
    val tanque2 = TanqueCilindro(alto = 70, diametro = 40)
    tanque2.imprimirInfo()

    println("------------------------------------------------")

    // Crear peces
    val tiburon = Tiburon()
    val payaso = PezPayaso()

    println("Tenemos un tiburón de color ${tiburon.color}")
    tiburon.comer()

    println("Tenemos un pez payaso de color ${payaso.color}")
    payaso.comer()

    println("\n   Fin de la simulación del Zoo Marino ")
}

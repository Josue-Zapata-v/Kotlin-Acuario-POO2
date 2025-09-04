package ZooMarino
import kotlin.math.PI

// Clase base abierta
open class Tanque(open  var largo: Int = 100, open var ancho: Int = 40, open var alto: Int = 50) {

    // Propiedad con getter/setter
    open var volumen: Int
        get() = (largo * ancho * alto) / 1000 // en litros
        set(valor) {
            alto = (valor * 1000) / (largo * ancho)
        }

    open val forma = "rectángulo"

    open var agua: Double = 0.0
        get() = volumen * 0.9  // 90% lleno

    init {
        println("Inicializando tanque de forma $forma")
    }

    constructor(numeroPeces: Int) : this() {
        val espacio = numeroPeces * 2000 * 1.1 // 2 L por pez + espacio extra
        alto = (espacio / (largo * ancho)).toInt()
    }

    open fun imprimirInfo() {
        println("Forma: $forma")
        println("Dimensiones: $largo x $ancho x $alto cm")
        println("Volumen: $volumen L | Agua: $agua L (${agua/volumen*100} % lleno)")
    }
}

// Subclase: tanque cilíndrico
class TanqueCilindro(override var alto: Int, var diametro: Int) :
    Tanque(largo = diametro, ancho = diametro, alto = alto) {

    override var volumen: Int
        get() = (PI * (diametro/2) * (diametro/2) * alto / 1000).toInt()
        set(valor) {
            alto = ((valor * 1000) / (PI * (diametro/2) * (diametro/2))).toInt()
        }

    override var agua: Double = volumen * 0.8
    override val forma = "cilindro"

    override fun imprimirInfo() {
        println("Forma: $forma")
        println("Diámetro: $diametro cm | Alto: $alto cm")
        println("Volumen: $volumen L | Agua: $agua L (${agua/volumen*100} % lleno)")
    }
}

package ZooMarino

// Clase abstracta
abstract class Pez {
    abstract val color: String
}

// Interfaz
interface AccionPez {
    fun comer()
}

// Implementaciones concretas
class Tiburon : Pez(), AccionPez {
    override val color: String = "gris"
    override fun comer() {
        println("El tiburón caza y come peces ")
    }
}

class PezPayaso : Pez(), AccionPez {
    override val color: String = "naranja"
    override fun comer() {
        println("El pez payaso come algas ")
    }
}

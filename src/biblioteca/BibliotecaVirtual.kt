package biblioteca

import kotlin.math.PI


abstract class Publicacion {
    abstract val titulo: String
    abstract val autor: String
    abstract fun obtenerInfo(): String
}


interface Prestable {
    fun prestar()
    fun devolver()
}


open class Biblioteca(open var nombre: String = "Mi Biblioteca",
                      open var capacidad: Int = 1000,
                      open var ubicacion: String = "Lima") {


    init {
        println("Inicializando biblioteca: $nombre")
    }

    init {
        println("Capacidad máxima: $capacidad libros")
    }


    open var librosActuales: Int = 0
        set(valor) {
            if (valor <= capacidad) {
                field = valor
                println("Libros actualizados: $field")
            } else {
                println("Error: Excede la capacidad máxima")
            }
        }


    open val porcentajeOcupacion: Double
        get() = (librosActuales.toDouble() / capacidad) * 100


    open val tipo = "tradicional"


    constructor(numeroSalas: Int) : this() {
        capacidad = numeroSalas * 500
        println("Biblioteca creada con $numeroSalas salas")
    }


    fun mostrarEstado() {
        println("=== Estado de la Biblioteca ===")
        println("Nombre: $nombre")
        println("Tipo: $tipo")
        println("Ubicación: $ubicacion")
        println("Libros: $librosActuales/$capacidad (${String.format("%.1f", porcentajeOcupacion)}% ocupado)")
    }
}


class BibliotecaDigital(override var nombre: String, var servidores: Int) :
    Biblioteca(nombre = nombre, capacidad = servidores * 10000) {


    override val tipo = "digital"


    var almacenamientoGB: Int = servidores * 1000


    override val porcentajeOcupacion: Double
        get() = (librosActuales.toDouble() / capacidad) * 100


    fun mostrarAlmacenamiento() {
        println("Almacenamiento disponible: $almacenamientoGB GB")
        println("Servidores activos: $servidores")
    }
}


class Libro(override val titulo: String, override val autor: String, val genero: String) :
    Publicacion(), Prestable {

    var prestado = false

    override fun obtenerInfo(): String {
        return "Libro: '$titulo' por $autor - Género: $genero"
    }

    override fun prestar() {
        if (!prestado) {
            prestado = true
            println(" Libro '$titulo' prestado exitosamente")
        } else {
            println(" El libro '$titulo' ya está prestado")
        }
    }

    override fun devolver() {
        if (prestado) {
            prestado = false
            println(" Libro '$titulo' devuelto exitosamente")
        } else {
            println(" El libro '$titulo' no estaba prestado")
        }
    }
}

class Revista(override val titulo: String, override val autor: String, val numero: Int) :
    Publicacion(), Prestable {

    var disponible = true

    override fun obtenerInfo(): String {
        return "Revista: '$titulo' #$numero por $autor"
    }

    override fun prestar() {
        if (disponible) {
            disponible = false
            println(" Revista '$titulo' #$numero prestada exitosamente")
        } else {
            println(" La revista '$titulo' #$numero no está disponible")
        }
    }

    override fun devolver() {
        if (!disponible) {
            disponible = true
            println(" Revista '$titulo' #$numero devuelta exitosamente")
        } else {
            println(" La revista '$titulo' #$numero ya estaba disponible")
        }
    }
}
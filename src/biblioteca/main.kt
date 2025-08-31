package biblioteca

fun crearBiblioteca() {
    println(" CREANDO BIBLIOTECAS ")


    val biblioteca1 = Biblioteca()
    biblioteca1.mostrarEstado()

    println()


    val biblioteca2 = Biblioteca(nombre = "Biblioteca Central", capacidad = 5000, ubicacion = "Centro de Lima")
    biblioteca2.librosActuales = 3500
    biblioteca2.mostrarEstado()

    println()

}

fun gestionarPublicaciones() {
    println("\n GESTIÓN DE PUBLICACIONES ")


    val libro1 = Libro("Cien años de soledad", "Gabriel García Márquez", "Realismo mágico")
    val libro2 = Libro("1984", "George Orwell", "Ciencia ficción")
    val revista1 = Revista("National Geographic", "Varios autores", 156)
    val revista2 = Revista("Scientific American", "Editores científicos", 89)


    println(libro1.obtenerInfo())
    println(libro2.obtenerInfo())
    println(revista1.obtenerInfo())
    println(revista2.obtenerInfo())

    println("\n--- SIMULANDO PRÉSTAMOS ---")


    libro1.prestar()
    libro1.prestar()
    libro1.devolver()
    libro1.devolver()

    println()

    revista1.prestar()
    revista2.prestar()
    revista1.devolver()
}

fun demostrarPolimorfismo() {
    println("\n POLIMORFISMO EN ACCIÓN ")


    val publicaciones: List<Publicacion> = listOf(
        Libro("El Quijote", "Cervantes", "Clásico"),
        Revista("Muy Interesante", "Varios", 234),
        Libro("Kotlin Programming", "Svetlana Isakova", "Programación")
    )


    publicaciones.forEach { publicacion ->
        println(publicacion.obtenerInfo())
    }

    println("\n--- USANDO INTERFAZ CON POLIMORFISMO ---")


    val prestables: List<Prestable> = listOf(
        Libro("Clean Code", "Robert Martin", "Programación"),
        Revista("IEEE Computer", "IEEE", 45)
    )


    prestables.forEach { item ->
        item.prestar()
    }
}

fun main() {
    println(" SISTEMA DE BIBLIOTECA VIRTUAL ")
    println("==================================")


    crearBiblioteca()
    gestionarPublicaciones()
    demostrarPolimorfismo()
}
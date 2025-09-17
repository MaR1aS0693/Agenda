package com.example.agenda

    fun main() {
        val agenda = Agenda()
        var opcion: Int

        do {
            println("\n....Mi Agenda....")
            println("1.Anadir un nuevo contacto")
            println("2.Mostrar todos los contactos")
            println("3.Buscar contactos")
            println("4.salir")
            println("Elige una opcion")
            opcion = readLine()?.toIntOrNull() ?: 0

            when (opcion) {
                1 -> {
                    print("Nombre: ")
                    val nombre = readLine().orEmpty()
                    print("Teléfono: ")
                    val telefono = readLine().orEmpty()
                    agenda.agregarContacto(nombre, telefono)
                }
                2 -> agenda.mostrarLosContactos()
                3 -> {
                    print("Nombre a buscar: ")
                    val nombre = readLine().orEmpty()
                    val contacto = agenda.buscarContacto(nombre)
                    if (contacto != null) {
                        println("Encontrado -> Nombre: ${contacto.nombre}, Teléfono: ${contacto.telefono}")
                    } else {
                        println("No se encontró el contacto.")
                    }
                }
                4 -> println("Saliendo...")
                else -> println("Opción no válida.")
            }
        } while (opcion != 4)


    }


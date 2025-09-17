package com.example.agenda
data class Contactos ( val nombre:String, val telefono: String)

class Agenda {
    private val contactos = mutableListOf<Contactos>()

    fun agregarContacto(nombre: String, telefono: String) {
        val nuevo = Contactos(nombre, telefono)
        contactos.add(nuevo)
        println("Contacto agregado")
    }

    fun mostrarLosContactos() {
        if (contactos.isEmpty()) {
            println("no ahi conctactos")

        } else {
            for (i in contactos.indices) {
                val c = contactos[i]
                println("${i + 1}.Nombre: ${c.nombre}, Telefono: ${c.telefono}")
            }

        }
    }

    fun buscarContacto(nombre: String): Contactos? {
        for (c in contactos) {
            if (c.nombre.equals(nombre, ignoreCase = true))
            {
                return c
            }
        }


        return null
    }

}
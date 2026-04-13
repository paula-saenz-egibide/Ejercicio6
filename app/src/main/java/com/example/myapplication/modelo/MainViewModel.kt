package com.example.myapplication.modelo

import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    var usuario: Usuario? = null

    val vehiculosDisponibles = listOf(
        Vehiculo("Seat Ibiza", "coche", 12000.0),
        Vehiculo("Audi A3", "coche", 25000.0),
        Vehiculo("BMW Serie 1", "coche", 30000.0),
        Vehiculo("Yamaha MT-07", "moto", 7000.0),
        Vehiculo("Honda CBR500R", "moto", 6500.0),
        Vehiculo("Kawasaki Ninja 400", "moto", 6000.0)
    )

    val vehiculosComprados = mutableListOf<String>()

    // Función para guardar usuario
    fun guardarUsuario(nombre: String, apellidos: String, edad: Int) {
        usuario = Usuario(nombre, apellidos, edad)
    }

    // Función para añadir vehículo comprado
    fun comprarVehiculo(nombre: String) {
        vehiculosComprados.add(nombre)
    }
}
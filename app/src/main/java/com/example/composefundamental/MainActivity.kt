package com.example.composefundamental // <-- ASEGÚRATE QUE SEA TU NOMBRE DE PAQUETE

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


class Persona(val nombre: String, val edad: Int, val ciudad: String) {
    fun saludar(): String = "Hola, me llamo $nombre y tengo $edad años."
    fun esMayorDeEdad(): Boolean = edad >= 18
}


class CuentaBancaria(val titular: String) {
    var saldo: Double = 0.0
    fun depositar(cantidad: Double) { saldo += cantidad }
    fun retirar(cantidad: Double): String {
        return if (cantidad <= saldo) {
            saldo -= cantidad
            "Retiro de $$cantidad realizado."
        } else "Error: Saldo insuficiente."
    }
}


open class Animal(val nombre: String, val edad: Int) {
    open fun hacerSonido() = "Sonido genérico."
}
class Perro(nombre: String, edad: Int) : Animal(nombre, edad) {
    override fun hacerSonido() = "Gooof"
}
class Gato(nombre: String, edad: Int) : Animal(nombre, edad) {
    override fun hacerSonido() = "Miau"
}


interface Figura {
    fun calcularArea(): Double
}
class Rectangulo(val base: Double, val altura: Double) : Figura {
    override fun calcularArea() = base * altura
}
class Circulo(val radio: Double) : Figura {
    override fun calcularArea() = Math.PI * radio * radio
}


abstract class Vehiculo(val marca: String, val velocidadMaxima: Int) {
    abstract fun tipoVehiculo(): String
}
class Auto(marca: String, velMax: Int) : Vehiculo(marca, velMax) {
    override fun tipoVehiculo() = "Auto"
}


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val p1 = Persona("Danna", 19, "León")
        Log.d("POO_EJERCICIO", p1.saludar())

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    PantallaResultados()
                }
            }
        }
    }
}

@Composable
fun PantallaResultados() {
    val scrollState = rememberScrollState()

    val p1 = Persona("Danna", 19, "León")
    val cuenta = CuentaBancaria("Santiago Martínez").apply { depositar(1000.0) }
    val miPerro = Perro("Bolillo", 3)
    val miRect = Rectangulo(5.0, 3.0)
    val miAuto = Auto("Seat", 180)

    Column(
        modifier = Modifier
            .padding(20.dp)
            .verticalScroll(scrollState)
    ) {
        Text("POO Kotlin", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))

        Seccion("01 Persona", "${p1.saludar()}\n¿Mayor de edad? ${p1.esMayorDeEdad()}")
        Seccion("02 Cuenta Bancaria", "Titular: ${cuenta.titular}\nSaldo: $${cuenta.saldo}")
        Seccion("03 Herencia", "Animal: ${miPerro.nombre}\nSonido: ${miPerro.hacerSonido()}")
        Seccion("04 Interfaz Figura", "Rectángulo (5x3)\nÁrea: ${miRect.calcularArea()}")
        Seccion("05 Polimorfismo", "${miAuto.tipoVehiculo()}: ${miAuto.marca}")

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun Seccion(titulo: String, contenido: String) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(titulo, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Text(contenido, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
package com.climaapi.app.data.model

/**
 * Clase base abstracta que representa datos meteorológicos generales.
 * Implementa herencia y polimorfismo mediante subclases especializadas.
 */
abstract class Weather(
    open val ciudad: String,
    open val temperatura: Double,
    open val humedad: Int
) {
    /**
     * Método polimórfico sobrescrito en cada subclase para mostrar
     * información específica según el tipo de objeto.
     */
    abstract fun mostrarClima(): String

    /**
     * Convierte la temperatura de Kelvin a Celsius.
     */
    fun temperaturaEnCelsius(): Double = temperatura - 273.15

    /**
     * Convierte la temperatura de Kelvin a Fahrenheit.
     */
    fun temperaturaEnFahrenheit(): Double = (temperatura - 273.15) * 9 / 5 + 32
}

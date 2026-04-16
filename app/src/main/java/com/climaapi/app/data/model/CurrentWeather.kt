package com.climaapi.app.data.model

/**
 * Subclase de Weather que representa el clima actual.
 * Agrega el estado del clima (soleado, lluvioso, etc.).
 * Demuestra herencia y polimorfismo al sobrescribir mostrarClima().
 */
class CurrentWeather(
    override val ciudad: String,
    override val temperatura: Double,
    override val humedad: Int,
    val estadoClima: String,
    val descripcion: String,
    val icono: String,
    val sensacionTermica: Double,
    val velocidadViento: Double
) : Weather(ciudad, temperatura, humedad) {

    /**
     * Implementación polimórfica: muestra información del clima actual.
     */
    override fun mostrarClima(): String {
        val tempC = String.format("%.1f", temperaturaEnCelsius())
        val sensacionC = String.format("%.1f", sensacionTermica - 273.15)
        return """
            🏙️ Ciudad: $ciudad
            🌡️ Temperatura: $tempC°C
            🌤️ Condición: $descripcion
            💧 Humedad: $humedad%
            🌬️ Viento: ${"%.1f".format(velocidadViento)} m/s
            🤔 Sensación térmica: $sensacionC°C
        """.trimIndent()
    }
}

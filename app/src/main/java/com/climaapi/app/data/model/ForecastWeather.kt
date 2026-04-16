package com.climaapi.app.data.model

/**
 * Subclase de Weather que representa el pronóstico extendido.
 * Agrega la fecha del pronóstico y probabilidad de precipitación.
 * Demuestra herencia y polimorfismo al sobrescribir mostrarClima().
 */
class ForecastWeather(
    override val ciudad: String,
    override val temperatura: Double,
    override val humedad: Int,
    val fecha: String,
    val descripcion: String,
    val icono: String,
    val probabilidadLluvia: Double,
    val tempMinima: Double,
    val tempMaxima: Double
) : Weather(ciudad, temperatura, humedad) {

    /**
     * Implementación polimórfica: muestra información del pronóstico extendido.
     */
    override fun mostrarClima(): String {
        val tempC = String.format("%.1f", temperaturaEnCelsius())
        val minC = String.format("%.1f", tempMinima - 273.15)
        val maxC = String.format("%.1f", tempMaxima - 273.15)
        val lluviaPorc = String.format("%.0f", probabilidadLluvia * 100)
        return """
            📅 Fecha: $fecha
            🏙️ Ciudad: $ciudad
            🌡️ Temperatura: $tempC°C (Mín: $minC°C / Máx: $maxC°C)
            🌤️ Condición: $descripcion
            💧 Humedad: $humedad%
            🌧️ Prob. lluvia: $lluviaPorc%
        """.trimIndent()
    }
}

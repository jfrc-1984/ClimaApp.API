package com.climaapi.app.util

/**
 * Objeto con constantes de configuración de la aplicación.
 */
object Constants {
    // Clave de la API de OpenWeatherMap
    const val API_KEY = "3db756d9571bfddacd1a4da033baf191"

    // URL de los íconos de OpenWeatherMap
    const val ICON_BASE_URL = "https://openweathermap.org/img/wn/"
    const val ICON_SUFFIX = "@2x.png"

    /**
     * Lista de ciudades populares para mostrar con bucle for.
     * Incluye ciudades internacionales representativas.
     */
    val CIUDADES_POPULARES = listOf(
        "Bogotá",
        "Madrid",
        "París",
        "Nueva York",
        "Ciudad de México",
        "Buenos Aires",
        "Lima",
        "Santiago",
        "Tokyo",
        "Londres"
    )

    /**
     * Función que genera la URL completa del ícono del clima.
     * @param iconCode Código del ícono devuelto por la API.
     * @return URL completa del ícono.
     */
    fun getIconUrl(iconCode: String): String =
        "$ICON_BASE_URL${iconCode}$ICON_SUFFIX"
}

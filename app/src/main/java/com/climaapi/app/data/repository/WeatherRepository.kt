package com.climaapi.app.data.repository

import com.climaapi.app.data.model.WeatherData
import com.climaapi.app.data.network.RetrofitClient
import com.climaapi.app.util.Resource

/**
 * Repositorio responsable de obtener datos meteorológicos de la API.
 * Actúa como única fuente de verdad entre la red y el ViewModel.
 * Separa la lógica de acceso a datos de la capa de UI.
 */
class WeatherRepository {

    private val apiService = RetrofitClient.weatherApiService
    private val apiKey = "3db756d9571bfddacd1a4da033baf191"

    /**
     * Función principal para obtener el clima de una ciudad.
     * Realiza la petición HTTP y procesa el JSON en objetos Kotlin.
     * @param ciudad Nombre de la ciudad a consultar.
     * @return Resource con los datos del clima o error.
     */
    suspend fun obtenerClima(ciudad: String): Resource<WeatherData> {
        return try {
            // Validación de entrada con estructura while lógica
            var intentos = 0
            var ciudadValida = ciudad.trim().isNotEmpty()
            while (!ciudadValida && intentos < 3) {
                intentos++
                ciudadValida = ciudad.trim().isNotEmpty()
            }

            if (!ciudadValida) {
                return Resource.Error("El nombre de la ciudad no puede estar vacío")
            }

            // Realizar la petición HTTP a la API de OpenWeatherMap
            val response = apiService.getCurrentWeather(
                city = ciudad.trim(),
                apiKey = apiKey
            )

            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    // Procesar JSON y convertir a objeto WeatherData
                    val weatherData = procesarRespuesta(body)
                    Resource.Success(weatherData)
                } else {
                    Resource.Error("Respuesta vacía del servidor")
                }
            } else {
                // Manejar códigos de error HTTP con estructura when
                val mensajeError = when (response.code()) {
                    401 -> "Clave de API inválida"
                    404 -> "Ciudad no encontrada. Verifique el nombre e intente nuevamente"
                    429 -> "Límite de solicitudes alcanzado. Intente más tarde"
                    500 -> "Error interno del servidor de clima"
                    503 -> "Servicio de clima no disponible temporalmente"
                    else -> "Error al obtener el clima (código: ${response.code()})"
                }
                Resource.Error(mensajeError)
            }
        } catch (e: java.net.UnknownHostException) {
            Resource.Error("Sin conexión a internet. Verifique su red e intente de nuevo")
        } catch (e: java.net.SocketTimeoutException) {
            Resource.Error("Tiempo de espera agotado. Verifique su conexión a internet")
        } catch (e: java.io.IOException) {
            Resource.Error("Error de red: ${e.localizedMessage ?: "Error desconocido"}")
        } catch (e: Exception) {
            Resource.Error("Error inesperado: ${e.localizedMessage ?: "Error desconocido"}")
        }
    }

    /**
     * Procesa la respuesta JSON de la API y la convierte en un objeto WeatherData.
     * Esta función modular separa la lógica de transformación de datos.
     * @param response Respuesta deserializada de la API.
     * @return Objeto WeatherData con los datos procesados.
     */
    private fun procesarRespuesta(response: com.climaapi.app.data.model.WeatherResponse): WeatherData {
        // Traducir descripciones del tiempo al español usando when
        val descripcionEspanol = traducirDescripcion(
            response.weather.firstOrNull()?.main ?: "Unknown"
        )

        return WeatherData(
            cityName = "${response.name}, ${response.sys.country}",
            temperature = response.main.temp,
            description = descripcionEspanol,
            humidity = response.main.humidity,
            icon = response.weather.firstOrNull()?.icon ?: "01d",
            feelsLike = response.main.feels_like,
            windSpeed = response.wind.speed,
            weatherMain = response.weather.firstOrNull()?.main ?: "Clear"
        )
    }

    /**
     * Traduce la condición meteorológica al español.
     * Usa estructura when para determinar la traducción.
     * @param condicion Condición en inglés devuelta por la API.
     * @return Condición traducida al español.
     */
    private fun traducirDescripcion(condicion: String): String {
        return when (condicion.lowercase()) {
            "clear" -> "Despejado"
            "clouds" -> "Nublado"
            "rain" -> "Lluvia"
            "drizzle" -> "Llovizna"
            "thunderstorm" -> "Tormenta eléctrica"
            "snow" -> "Nieve"
            "mist" -> "Neblina"
            "smoke" -> "Humo"
            "haze" -> "Bruma"
            "dust" -> "Polvo"
            "fog" -> "Niebla"
            "sand" -> "Arena"
            "ash" -> "Ceniza volcánica"
            "squall" -> "Chubascos"
            "tornado" -> "Tornado"
            else -> "Condición desconocida"
        }
    }
}

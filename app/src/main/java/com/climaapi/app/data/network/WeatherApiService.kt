package com.climaapi.app.data.network

import com.climaapi.app.data.model.WeatherResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Interfaz de servicio de la API que define los endpoints de OpenWeatherMap.
 * Clase responsable de realizar las peticiones HTTP mediante Retrofit.
 */
interface WeatherApiService {

    /**
     * Obtiene el clima actual de una ciudad por nombre.
     * @param city Nombre de la ciudad a buscar.
     * @param apiKey Clave de la API de OpenWeatherMap.
     * @param lang Idioma de la respuesta (es = español).
     * @return Respuesta con los datos meteorológicos.
     */
    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("lang") lang: String = "es"
    ): Response<WeatherResponse>
}

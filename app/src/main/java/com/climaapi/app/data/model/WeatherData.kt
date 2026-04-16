package com.climaapi.app.data.model

/**
 * Data class que modela la respuesta JSON de la API de OpenWeatherMap.
 * Mapea directamente la estructura del JSON recibido.
 */
data class WeatherData(
    val cityName: String,
    val temperature: Double,
    val description: String,
    val humidity: Int,
    val icon: String,
    val feelsLike: Double,
    val windSpeed: Double,
    val weatherMain: String
)

/**
 * Data classes para deserializar el JSON de OpenWeatherMap
 */
data class WeatherResponse(
    val name: String,
    val main: MainData,
    val weather: List<WeatherInfo>,
    val wind: WindData,
    val sys: SysData,
    val visibility: Int,
    val cod: Int
)

data class MainData(
    val temp: Double,
    val feels_like: Double,
    val temp_min: Double,
    val temp_max: Double,
    val pressure: Int,
    val humidity: Int
)

data class WeatherInfo(
    val id: Int,
    val main: String,
    val description: String,
    val icon: String
)

data class WindData(
    val speed: Double,
    val deg: Int
)

data class SysData(
    val country: String,
    val sunrise: Long,
    val sunset: Long
)

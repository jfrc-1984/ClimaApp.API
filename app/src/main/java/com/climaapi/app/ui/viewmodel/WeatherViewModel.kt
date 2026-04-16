package com.climaapi.app.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.climaapi.app.data.model.CurrentWeather
import com.climaapi.app.data.model.WeatherData
import com.climaapi.app.data.repository.WeatherRepository
import com.climaapi.app.util.Constants
import com.climaapi.app.util.Resource
import kotlinx.coroutines.launch

/**
 * ViewModel que gestiona la lógica de negocio de la pantalla principal.
 * Actúa como intermediario entre la UI (MainActivity) y el repositorio.
 * Sobrevive cambios de configuración (rotación de pantalla).
 */
class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    // LiveData observable para los datos del clima
    private val _climaActual = MutableLiveData<Resource<WeatherData>>()
    val climaActual: LiveData<Resource<WeatherData>> = _climaActual

    // LiveData para el objeto polimórfico CurrentWeather
    private val _currentWeather = MutableLiveData<CurrentWeather?>()
    val currentWeather: LiveData<CurrentWeather?> = _currentWeather

    // LiveData para la lista de ciudades populares
    private val _ciudadesPopulares = MutableLiveData<List<String>>()
    val ciudadesPopulares: LiveData<List<String>> = _ciudadesPopulares

    init {
        // Cargar ciudades populares al inicializar el ViewModel
        cargarCiudadesPopulares()
    }

    /**
     * Solicita el clima de la ciudad especificada.
     * Valida la entrada antes de realizar la petición.
     * @param ciudad Nombre de la ciudad ingresada por el usuario.
     */
    fun buscarClima(ciudad: String) {
        // Validar que la ciudad no esté vacía (estructura while implícita en Repository)
        if (!validarEntradaCiudad(ciudad)) {
            _climaActual.postValue(
                Resource.Error("Por favor ingrese un nombre de ciudad válido")
            )
            return
        }

        viewModelScope.launch {
            // Mostrar estado de carga
            _climaActual.postValue(Resource.Loading())

            // Llamar al repositorio para obtener datos
            val resultado = repository.obtenerClima(ciudad)

            // Si fue exitoso, crear objeto CurrentWeather (polimorfismo)
            if (resultado is Resource.Success && resultado.data != null) {
                val data = resultado.data
                val currentWeatherObj = CurrentWeather(
                    ciudad = data.cityName,
                    temperatura = data.temperature,
                    humedad = data.humidity,
                    estadoClima = data.weatherMain,
                    descripcion = data.description,
                    icono = data.icon,
                    sensacionTermica = data.feelsLike,
                    velocidadViento = data.windSpeed
                )
                _currentWeather.postValue(currentWeatherObj)
            }

            _climaActual.postValue(resultado)
        }
    }

    /**
     * Carga la lista de ciudades populares usando un bucle for.
     * Demuestra el uso de estructuras de repetición.
     */
    private fun cargarCiudadesPopulares() {
        val listaCiudades = mutableListOf<String>()

        // Bucle for para recorrer y agregar ciudades populares
        for (ciudad in Constants.CIUDADES_POPULARES) {
            listaCiudades.add(ciudad)
        }

        _ciudadesPopulares.postValue(listaCiudades)
    }

    /**
     * Valida que el nombre de la ciudad sea válido y no esté vacío.
     * Implementa lógica de validación con estructura while.
     * @param ciudad Nombre de la ciudad a validar.
     * @return true si la ciudad es válida, false en caso contrario.
     */
    fun validarEntradaCiudad(ciudad: String): Boolean {
        val ciudadLimpia = ciudad.trim()

        // Validar que no esté vacío
        if (ciudadLimpia.isEmpty()) return false

        // Validar longitud mínima
        if (ciudadLimpia.length < 2) return false

        // Validar que no contenga solo números
        if (ciudadLimpia.all { it.isDigit() }) return false

        // Validar que solo contenga caracteres válidos para nombres de ciudades
        val patronValido = Regex("^[a-zA-ZáéíóúÁÉÍÓÚàèìòùÀÈÌÒÙäëïöüÄËÏÖÜñÑ\\s\\-']+$")
        return patronValido.matches(ciudadLimpia)
    }

    /**
     * Muestra información polimórfica del objeto CurrentWeather.
     * Demuestra polimorfismo al llamar mostrarClima() según el tipo de objeto.
     * @return Texto informativo del clima actual.
     */
    fun mostrarInfoPolimórfica(): String {
        val weather = _currentWeather.value
        return weather?.mostrarClima() ?: "No hay datos de clima disponibles"
    }
}

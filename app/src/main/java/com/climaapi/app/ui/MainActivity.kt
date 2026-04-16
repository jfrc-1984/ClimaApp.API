package com.climaapi.app.ui

import android.content.res.ColorStateList
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.climaapi.app.R
import com.climaapi.app.databinding.ActivityMainBinding
import com.climaapi.app.ui.viewmodel.WeatherViewModel
import com.climaapi.app.util.Constants
import com.climaapi.app.util.Resource
import com.google.android.material.chip.Chip

/**
 * Actividad principal que actúa como controlador de la UI.
 * Solo es responsable de la interfaz gráfica; toda la lógica está en el ViewModel.
 * Implementa el patrón MVVM observando LiveData del ViewModel.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: WeatherViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarUI()
        configurarObservadores()
        configurarEventos()
    }

    /**
     * Configura los componentes iniciales de la interfaz de usuario.
     */
    private fun configurarUI() {
        // Ocultar panel de resultados inicialmente
        binding.cardResultados.visibility = View.GONE
        binding.cardError.visibility = View.GONE
        binding.progressBar.visibility = View.GONE
        binding.cardInfoExtra.visibility = View.GONE

        // Configurar hint y estado inicial
        binding.etCiudad.hint = getString(R.string.hint_ciudad)
    }

    /**
     * Configura los observadores de LiveData del ViewModel.
     * La Activity reacciona automáticamente a los cambios de datos.
     */
    private fun configurarObservadores() {
        // Observar el estado del clima actual
        viewModel.climaActual.observe(this) { recurso ->
            when (recurso) {
                is Resource.Loading -> mostrarCargando()
                is Resource.Success -> {
                    recurso.data?.let { datos ->
                        mostrarResultados(datos)
                    }
                }
                is Resource.Error -> {
                    mostrarError(recurso.message ?: getString(R.string.error_generico))
                }
            }
        }

        // Observar ciudades populares y mostrarlas como chips con bucle for
        viewModel.ciudadesPopulares.observe(this) { ciudades ->
            mostrarChipsCiudades(ciudades)
        }
    }

    /**
     * Configura los listeners de eventos de los elementos de la UI.
     */
    private fun configurarEventos() {
        // Botón de búsqueda
        binding.btnBuscar.setOnClickListener {
            val ciudad = binding.etCiudad.text.toString()
            buscarClimaConValidacion(ciudad)
        }

        // Acción del teclado - Enter para buscar
        binding.etCiudad.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                val ciudad = binding.etCiudad.text.toString()
                buscarClimaConValidacion(ciudad)
                true
            } else {
                false
            }
        }

        // Validación en tiempo real del campo de texto (estructura while lógica)
        binding.etCiudad.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                val texto = s?.toString() ?: ""

                // Validar en tiempo real y mostrar retroalimentación visual
                if (texto.isNotEmpty()) {
                    val esValido = viewModel.validarEntradaCiudad(texto)
                    if (!esValido && texto.length > 1) {
                        binding.tilCiudad.error = getString(R.string.error_ciudad_invalida)
                        binding.btnBuscar.isEnabled = false
                    } else {
                        binding.tilCiudad.error = null
                        binding.btnBuscar.isEnabled = true
                    }
                } else {
                    binding.tilCiudad.error = null
                    binding.btnBuscar.isEnabled = true
                }
            }
        })
    }

    /**
     * Realiza la búsqueda del clima con validación previa.
     * @param ciudad Nombre de la ciudad a buscar.
     */
    private fun buscarClimaConValidacion(ciudad: String) {
        // Ocultar teclado
        ocultarTeclado()

        // Validar entrada
        if (ciudad.trim().isEmpty()) {
            binding.tilCiudad.error = getString(R.string.error_ciudad_vacia)
            Toast.makeText(this, getString(R.string.error_ciudad_vacia), Toast.LENGTH_SHORT).show()
            return
        }

        if (!viewModel.validarEntradaCiudad(ciudad)) {
            binding.tilCiudad.error = getString(R.string.error_ciudad_invalida)
            return
        }

        binding.tilCiudad.error = null
        viewModel.buscarClima(ciudad)
    }

    /**
     * Muestra las ciudades populares como Chips interactivos.
     * Usa un bucle for para crear cada chip dinámicamente.
     * @param ciudades Lista de ciudades populares.
     */
    private fun mostrarChipsCiudades(ciudades: List<String>) {
        binding.chipGroupCiudades.removeAllViews()

        // Bucle for: recorrer lista de ciudades populares y crear un Chip por cada una
        for (ciudad in ciudades) {
            val chip = Chip(this).apply {
                text = ciudad
                isClickable = true
                isCheckable = false
                chipBackgroundColor = ColorStateList.valueOf(
                    ContextCompat.getColor(this@MainActivity, R.color.chip_background)
                )
                setTextColor(ContextCompat.getColor(this@MainActivity, R.color.chip_text))
                setOnClickListener {
                    binding.etCiudad.setText(ciudad)
                    buscarClimaConValidacion(ciudad)
                }
            }
            binding.chipGroupCiudades.addView(chip)
        }
    }

    /**
     * Muestra el indicador de carga mientras se obtienen los datos.
     */
    private fun mostrarCargando() {
        binding.progressBar.visibility = View.VISIBLE
        binding.cardResultados.visibility = View.GONE
        binding.cardError.visibility = View.GONE
        binding.cardInfoExtra.visibility = View.GONE
        binding.btnBuscar.isEnabled = false
    }

    /**
     * Muestra los resultados del clima en la UI.
     * Función modular y reutilizable para actualizar todos los campos.
     * Usa estructura when para cambiar el fondo según la condición climática.
     * @param datos Datos del clima obtenidos de la API.
     */
    private fun mostrarResultados(datos: com.climaapi.app.data.model.WeatherData) {
        binding.progressBar.visibility = View.GONE
        binding.tvError.visibility = View.GONE
        binding.cardResultados.visibility = View.VISIBLE
        binding.cardInfoExtra.visibility = View.VISIBLE
        binding.btnBuscar.isEnabled = true

        // Mostrar datos en la UI
        binding.tvCiudad.text = datos.cityName
        val tempC = String.format("%.1f", datos.temperature - 273.15)
        binding.tvTemperatura.text = "$tempC°C"
        binding.tvCondicion.text = datos.description
        binding.tvHumedad.text = "💧 ${datos.humidity}%"

        val sensacionC = String.format("%.1f", datos.feelsLike - 273.15)
        binding.tvSensacion.text = "🌡️ Sensación: $sensacionC°C"
        binding.tvViento.text = "🌬️ Viento: ${"%.1f".format(datos.windSpeed)} m/s"

        // Cargar ícono del clima usando Glide
        cargarIconoClima(datos.icon)

        // Cambiar fondo y colores según la condición climática (estructura when)
        actualizarTemaVisual(datos.weatherMain)

        // Mostrar información polimórfica del ViewModel
        val infoPolimorfica = viewModel.mostrarInfoPolimórfica()
        binding.tvInfoDetalle.text = infoPolimorfica
    }

    /**
     * Carga el ícono del clima desde la URL de OpenWeatherMap usando Glide.
     * @param iconCode Código del ícono devuelto por la API.
     */
    private fun cargarIconoClima(iconCode: String) {
        val iconUrl = Constants.getIconUrl(iconCode)
        Glide.with(this)
            .load(iconUrl)
            .placeholder(R.drawable.ic_weather_placeholder)
            .error(R.drawable.ic_weather_placeholder)
            .into(binding.ivIconoClima)
    }

    /**
     * Actualiza el tema visual (fondo, colores) según la condición climática.
     * Usa estructura when para determinar el estilo correspondiente.
     * @param condicion Condición climática principal (Clear, Rain, Clouds, etc.).
     */
    private fun actualizarTemaVisual(condicion: String) {
        val (colorFondo, colorCard, emoji) = when (condicion.lowercase()) {
            "clear" -> Triple(
                R.color.bg_soleado,
                R.color.card_soleado,
                "☀️"
            )
            "clouds" -> Triple(
                R.color.bg_nublado,
                R.color.card_nublado,
                "☁️"
            )
            "rain", "drizzle" -> Triple(
                R.color.bg_lluvia,
                R.color.card_lluvia,
                "🌧️"
            )
            "thunderstorm" -> Triple(
                R.color.bg_tormenta,
                R.color.card_tormenta,
                "⛈️"
            )
            "snow" -> Triple(
                R.color.bg_nieve,
                R.color.card_nieve,
                "❄️"
            )
            "mist", "fog", "haze", "smoke" -> Triple(
                R.color.bg_niebla,
                R.color.card_niebla,
                "🌫️"
            )
            else -> Triple(
                R.color.bg_default,
                R.color.card_default,
                "🌤️"
            )
        }

        // Aplicar el color de fondo principal
        binding.root.setBackgroundColor(ContextCompat.getColor(this, colorFondo))

        // Aplicar color a la tarjeta de resultados
        binding.cardResultados.setCardBackgroundColor(
            ContextCompat.getColor(this, colorCard)
        )

        // Mostrar emoji en el campo de condición
        binding.tvCondicion.text = "$emoji ${binding.tvCondicion.text}"
    }

    /**
     * Muestra un mensaje de error en la UI.
     * @param mensaje Mensaje de error a mostrar.
     */
    private fun mostrarError(mensaje: String) {
        binding.progressBar.visibility = View.GONE
        binding.cardResultados.visibility = View.GONE
        binding.cardInfoExtra.visibility = View.GONE
        binding.cardError.visibility = View.VISIBLE
        binding.tvError.text = "\u274c $mensaje"
        binding.btnBuscar.isEnabled = true

        // Restaurar fondo predeterminado
        binding.root.setBackgroundColor(
            ContextCompat.getColor(this, R.color.bg_default)
        )
    }

    /**
     * Oculta el teclado virtual.
     */
    private fun ocultarTeclado() {
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(binding.root.windowToken, 0)
    }
}

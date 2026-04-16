# ClimaAPI 🌤️

**ClimaAPI** es una aplicación Android moderna desarrollada en Kotlin que permite consultar el clima de cualquier ciudad del mundo en tiempo real utilizando la API de **OpenWeatherMap**.

## ✨ Características

- 🔍 **Búsqueda en tiempo real:** Consulta el clima de cualquier ciudad introduciendo su nombre.
- 🌍 **Ciudades populares:** Acceso rápido a las condiciones climáticas de las ciudades más importantes del mundo.
- 📋 **Detalles completos:** Muestra temperatura, sensación térmica, humedad, viento y descripción del estado del cielo.
- 🎨 **Interfaz intuitiva:** Diseño basado en Material Design 3 con iconos dinámicos y estados de carga.
- 🛠️ **Arquitectura robusta:** Implementa patrones modernos como MVVM (Model-View-ViewModel), Corrutinas y View Binding.

## 🚀 Requisitos previos

Para ejecutar este proyecto, asegúrate de tener instalado:

- **Android Studio Jellyfish (2023.3.1)** o superior.
- **JDK 17**.
- **Android SDK** para el nivel de API 34.
- Un dispositivo físico o emulador con **Android 7.0 (API 24)** o superior.

## 🛠️ Tecnologías utilizadas

- **Lenguaje:** Kotlin 1.9.22
- **Network:** Retrofit 2.9.0 & OkHttp 4.12.0
- **Image Loading:** Glide 4.16.0
- **Asincronía:** Kotlin Coroutines
- **UI:** Material Components & ConstraintLayout
- **Build System:** Gradle 8.5

## 📦 Configuración e Instalación

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/tu-usuario/Clima-API.git
   ```

2. **Abrir en Android Studio:**
   - Selecciona "Open" y busca la carpeta del proyecto.
   - Espera a que Gradle sincronice todas las dependencias.

3. **Configuración de la API Key:**
   - La aplicación ya incluye una API Key de prueba en `com.climaapi.app.util.Constants`.
   - Si deseas usar tu propia clave, regístrate en [OpenWeatherMap](https://openweathermap.org/api) y reemplaza el valor de `API_KEY` en dicha clase:
     ```kotlin
     const val API_KEY = "TU_API_KEY_AQUÍ"
     ```

4. **Compilar y Ejecutar:**
   - Haz clic en el botón **Run** (icono de play verde) en la barra superior de Android Studio.
   - Selecciona tu dispositivo o emulador conectado.

## 📂 Estructura del Proyecto

- `data/`: Contiene los modelos de datos, el servicio de API de Retrofit y el repositorio.
- `ui/`: Implementación de la `MainActivity` y la lógica de la interfaz de usuario.
- `util/`: Clases de utilidad, constantes y gestión de recursos.
- `res/`: Recursos visuales, layouts, temas y traducciones.

---
Desarrollado con ❤️ para los amantes de la meteorología.

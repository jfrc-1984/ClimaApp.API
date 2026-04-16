package com.climaapi.app.util

/**
 * Clase sellada que envuelve los posibles estados de una operación asíncrona.
 * Permite manejar éxito, error y estado de carga de forma tipada.
 */
sealed class Resource<T>(
    val data: T? = null,
    val message: String? = null
) {
    /**
     * Estado de éxito con los datos obtenidos.
     */
    class Success<T>(data: T) : Resource<T>(data)

    /**
     * Estado de error con mensaje descriptivo.
     */
    class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)

    /**
     * Estado de carga mientras se procesa la petición.
     */
    class Loading<T> : Resource<T>()
}

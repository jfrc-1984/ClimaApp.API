package com.climaapi.app.data.network;

/**
 * Interfaz de servicio de la API que define los endpoints de OpenWeatherMap.
 * Clase responsable de realizar las peticiones HTTP mediante Retrofit.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/climaapi/app/data/network/WeatherApiService;", "", "getCurrentWeather", "Lretrofit2/Response;", "Lcom/climaapi/app/data/model/WeatherResponse;", "city", "", "apiKey", "lang", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface WeatherApiService {
    
    /**
     * Obtiene el clima actual de una ciudad por nombre.
     * @param city Nombre de la ciudad a buscar.
     * @param apiKey Clave de la API de OpenWeatherMap.
     * @param lang Idioma de la respuesta (es = español).
     * @return Respuesta con los datos meteorológicos.
     */
    @retrofit2.http.GET(value = "weather")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCurrentWeather(@retrofit2.http.Query(value = "q")
    @org.jetbrains.annotations.NotNull()
    java.lang.String city, @retrofit2.http.Query(value = "appid")
    @org.jetbrains.annotations.NotNull()
    java.lang.String apiKey, @retrofit2.http.Query(value = "lang")
    @org.jetbrains.annotations.NotNull()
    java.lang.String lang, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.climaapi.app.data.model.WeatherResponse>> $completion);
    
    /**
     * Interfaz de servicio de la API que define los endpoints de OpenWeatherMap.
     * Clase responsable de realizar las peticiones HTTP mediante Retrofit.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}
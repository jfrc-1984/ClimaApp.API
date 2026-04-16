package com.climaapi.app.data.network;

/**
 * Singleton que provee la instancia configurada de Retrofit y el servicio de la API.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0016"}, d2 = {"Lcom/climaapi/app/data/network/RetrofitClient;", "", "()V", "BASE_URL", "", "TIMEOUT_SECONDS", "", "loggingInterceptor", "Lokhttp3/logging/HttpLoggingInterceptor;", "okHttpClient", "Lokhttp3/OkHttpClient;", "retrofit", "Lretrofit2/Retrofit;", "getRetrofit", "()Lretrofit2/Retrofit;", "retrofit$delegate", "Lkotlin/Lazy;", "weatherApiService", "Lcom/climaapi/app/data/network/WeatherApiService;", "getWeatherApiService", "()Lcom/climaapi/app/data/network/WeatherApiService;", "weatherApiService$delegate", "app_debug"})
public final class RetrofitClient {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String BASE_URL = "https://api.openweathermap.org/data/2.5/";
    private static final long TIMEOUT_SECONDS = 30L;
    
    /**
     * Interceptor de logging para depuración de peticiones HTTP.
     */
    @org.jetbrains.annotations.NotNull()
    private static final okhttp3.logging.HttpLoggingInterceptor loggingInterceptor = null;
    
    /**
     * Cliente OkHttp configurado con timeouts y logging.
     */
    @org.jetbrains.annotations.NotNull()
    private static final okhttp3.OkHttpClient okHttpClient = null;
    
    /**
     * Instancia única de Retrofit configurada con la URL base y Gson converter.
     */
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.Lazy retrofit$delegate = null;
    
    /**
     * Servicio de la API listo para usar.
     */
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.Lazy weatherApiService$delegate = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.climaapi.app.data.network.RetrofitClient INSTANCE = null;
    
    private RetrofitClient() {
        super();
    }
    
    /**
     * Instancia única de Retrofit configurada con la URL base y Gson converter.
     */
    private final retrofit2.Retrofit getRetrofit() {
        return null;
    }
    
    /**
     * Servicio de la API listo para usar.
     */
    @org.jetbrains.annotations.NotNull()
    public final com.climaapi.app.data.network.WeatherApiService getWeatherApiService() {
        return null;
    }
}
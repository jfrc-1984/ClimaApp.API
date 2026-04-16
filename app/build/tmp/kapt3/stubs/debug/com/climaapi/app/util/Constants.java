package com.climaapi.app.util;

/**
 * Objeto con constantes de configuración de la aplicación.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/climaapi/app/util/Constants;", "", "()V", "API_KEY", "", "CIUDADES_POPULARES", "", "getCIUDADES_POPULARES", "()Ljava/util/List;", "ICON_BASE_URL", "ICON_SUFFIX", "getIconUrl", "iconCode", "app_debug"})
public final class Constants {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String API_KEY = "3db756d9571bfddacd1a4da033baf191";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ICON_BASE_URL = "https://openweathermap.org/img/wn/";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ICON_SUFFIX = "@2x.png";
    
    /**
     * Lista de ciudades populares para mostrar con bucle for.
     * Incluye ciudades internacionales representativas.
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> CIUDADES_POPULARES = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.climaapi.app.util.Constants INSTANCE = null;
    
    private Constants() {
        super();
    }
    
    /**
     * Lista de ciudades populares para mostrar con bucle for.
     * Incluye ciudades internacionales representativas.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getCIUDADES_POPULARES() {
        return null;
    }
    
    /**
     * Función que genera la URL completa del ícono del clima.
     * @param iconCode Código del ícono devuelto por la API.
     * @return URL completa del ícono.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getIconUrl(@org.jetbrains.annotations.NotNull()
    java.lang.String iconCode) {
        return null;
    }
}
package com.climaapi.app.data.model;

/**
 * Subclase de Weather que representa el pronóstico extendido.
 * Agrega la fecha del pronóstico y probabilidad de precipitación.
 * Demuestra herencia y polimorfismo al sobrescribir mostrarClima().
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u000eJ\b\u0010\u001b\u001a\u00020\u0003H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017\u00a8\u0006\u001c"}, d2 = {"Lcom/climaapi/app/data/model/ForecastWeather;", "Lcom/climaapi/app/data/model/Weather;", "ciudad", "", "temperatura", "", "humedad", "", "fecha", "descripcion", "icono", "probabilidadLluvia", "tempMinima", "tempMaxima", "(Ljava/lang/String;DILjava/lang/String;Ljava/lang/String;Ljava/lang/String;DDD)V", "getCiudad", "()Ljava/lang/String;", "getDescripcion", "getFecha", "getHumedad", "()I", "getIcono", "getProbabilidadLluvia", "()D", "getTempMaxima", "getTempMinima", "getTemperatura", "mostrarClima", "app_debug"})
public final class ForecastWeather extends com.climaapi.app.data.model.Weather {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String ciudad = null;
    private final double temperatura = 0.0;
    private final int humedad = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String fecha = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String descripcion = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String icono = null;
    private final double probabilidadLluvia = 0.0;
    private final double tempMinima = 0.0;
    private final double tempMaxima = 0.0;
    
    public ForecastWeather(@org.jetbrains.annotations.NotNull()
    java.lang.String ciudad, double temperatura, int humedad, @org.jetbrains.annotations.NotNull()
    java.lang.String fecha, @org.jetbrains.annotations.NotNull()
    java.lang.String descripcion, @org.jetbrains.annotations.NotNull()
    java.lang.String icono, double probabilidadLluvia, double tempMinima, double tempMaxima) {
        super(null, 0.0, 0);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getCiudad() {
        return null;
    }
    
    @java.lang.Override()
    public double getTemperatura() {
        return 0.0;
    }
    
    @java.lang.Override()
    public int getHumedad() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getFecha() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDescripcion() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getIcono() {
        return null;
    }
    
    public final double getProbabilidadLluvia() {
        return 0.0;
    }
    
    public final double getTempMinima() {
        return 0.0;
    }
    
    public final double getTempMaxima() {
        return 0.0;
    }
    
    /**
     * Implementación polimórfica: muestra información del pronóstico extendido.
     */
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String mostrarClima() {
        return null;
    }
}
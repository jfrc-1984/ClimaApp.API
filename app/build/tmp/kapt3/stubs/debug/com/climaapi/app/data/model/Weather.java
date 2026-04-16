package com.climaapi.app.data.model;

/**
 * Clase base abstracta que representa datos meteorológicos generales.
 * Implementa herencia y polimorfismo mediante subclases especializadas.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u000f\u001a\u00020\u0003H&J\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0012"}, d2 = {"Lcom/climaapi/app/data/model/Weather;", "", "ciudad", "", "temperatura", "", "humedad", "", "(Ljava/lang/String;DI)V", "getCiudad", "()Ljava/lang/String;", "getHumedad", "()I", "getTemperatura", "()D", "mostrarClima", "temperaturaEnCelsius", "temperaturaEnFahrenheit", "app_debug"})
public abstract class Weather {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String ciudad = null;
    private final double temperatura = 0.0;
    private final int humedad = 0;
    
    public Weather(@org.jetbrains.annotations.NotNull()
    java.lang.String ciudad, double temperatura, int humedad) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getCiudad() {
        return null;
    }
    
    public double getTemperatura() {
        return 0.0;
    }
    
    public int getHumedad() {
        return 0;
    }
    
    /**
     * Método polimórfico sobrescrito en cada subclase para mostrar
     * información específica según el tipo de objeto.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract java.lang.String mostrarClima();
    
    /**
     * Convierte la temperatura de Kelvin a Celsius.
     */
    public final double temperaturaEnCelsius() {
        return 0.0;
    }
    
    /**
     * Convierte la temperatura de Kelvin a Fahrenheit.
     */
    public final double temperaturaEnFahrenheit() {
        return 0.0;
    }
}
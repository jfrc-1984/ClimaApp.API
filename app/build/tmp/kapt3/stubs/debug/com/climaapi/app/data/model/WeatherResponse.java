package com.climaapi.app.data.model;

/**
 * Data classes para deserializar el JSON de OpenWeatherMap
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\t\u0010!\u001a\u00020\nH\u00c6\u0003J\t\u0010\"\u001a\u00020\fH\u00c6\u0003J\t\u0010#\u001a\u00020\u000eH\u00c6\u0003J\t\u0010$\u001a\u00020\u000eH\u00c6\u0003JU\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u00c6\u0001J\u0013\u0010&\u001a\u00020\'2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010)\u001a\u00020\u000eH\u00d6\u0001J\t\u0010*\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d\u00a8\u0006+"}, d2 = {"Lcom/climaapi/app/data/model/WeatherResponse;", "", "name", "", "main", "Lcom/climaapi/app/data/model/MainData;", "weather", "", "Lcom/climaapi/app/data/model/WeatherInfo;", "wind", "Lcom/climaapi/app/data/model/WindData;", "sys", "Lcom/climaapi/app/data/model/SysData;", "visibility", "", "cod", "(Ljava/lang/String;Lcom/climaapi/app/data/model/MainData;Ljava/util/List;Lcom/climaapi/app/data/model/WindData;Lcom/climaapi/app/data/model/SysData;II)V", "getCod", "()I", "getMain", "()Lcom/climaapi/app/data/model/MainData;", "getName", "()Ljava/lang/String;", "getSys", "()Lcom/climaapi/app/data/model/SysData;", "getVisibility", "getWeather", "()Ljava/util/List;", "getWind", "()Lcom/climaapi/app/data/model/WindData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
public final class WeatherResponse {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String name = null;
    @org.jetbrains.annotations.NotNull()
    private final com.climaapi.app.data.model.MainData main = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.climaapi.app.data.model.WeatherInfo> weather = null;
    @org.jetbrains.annotations.NotNull()
    private final com.climaapi.app.data.model.WindData wind = null;
    @org.jetbrains.annotations.NotNull()
    private final com.climaapi.app.data.model.SysData sys = null;
    private final int visibility = 0;
    private final int cod = 0;
    
    public WeatherResponse(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    com.climaapi.app.data.model.MainData main, @org.jetbrains.annotations.NotNull()
    java.util.List<com.climaapi.app.data.model.WeatherInfo> weather, @org.jetbrains.annotations.NotNull()
    com.climaapi.app.data.model.WindData wind, @org.jetbrains.annotations.NotNull()
    com.climaapi.app.data.model.SysData sys, int visibility, int cod) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.climaapi.app.data.model.MainData getMain() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.climaapi.app.data.model.WeatherInfo> getWeather() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.climaapi.app.data.model.WindData getWind() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.climaapi.app.data.model.SysData getSys() {
        return null;
    }
    
    public final int getVisibility() {
        return 0;
    }
    
    public final int getCod() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.climaapi.app.data.model.MainData component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.climaapi.app.data.model.WeatherInfo> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.climaapi.app.data.model.WindData component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.climaapi.app.data.model.SysData component5() {
        return null;
    }
    
    public final int component6() {
        return 0;
    }
    
    public final int component7() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.climaapi.app.data.model.WeatherResponse copy(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    com.climaapi.app.data.model.MainData main, @org.jetbrains.annotations.NotNull()
    java.util.List<com.climaapi.app.data.model.WeatherInfo> weather, @org.jetbrains.annotations.NotNull()
    com.climaapi.app.data.model.WindData wind, @org.jetbrains.annotations.NotNull()
    com.climaapi.app.data.model.SysData sys, int visibility, int cod) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}
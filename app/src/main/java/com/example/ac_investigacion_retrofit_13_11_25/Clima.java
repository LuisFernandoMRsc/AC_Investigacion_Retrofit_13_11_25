package com.example.ac_investigacion_retrofit_13_11_25;

public class Clima {

    private int id;
    private String ciudad;
    private String temperature;
    private String wind;
    private String description;

    public Clima() {}

    // GETTERS Y SETTERS
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getTemperature() { return temperature; }
    public void setTemperature(String temperature) { this.temperature = temperature; }

    public String getWind() { return wind; }
    public void setWind(String wind) { this.wind = wind; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

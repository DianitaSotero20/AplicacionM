package com.example.eventspace.models;

import com.google.gson.annotations.SerializedName;

public class Salon {

    @SerializedName("id_salon")
    private int idSalon;

    @SerializedName("nombre")
    private String nombre;

    @SerializedName("descripcion")
    private String descripcion;

    @SerializedName("capacidad_minima")
    private int capacidadMinima;

    @SerializedName("capacidad_maxima")
    private int capacidadMaxima;

    @SerializedName("direccion")
    private String direccion;

    @SerializedName("colonia")
    private String colonia;

    @SerializedName("ciudad")
    private String ciudad;

    @SerializedName("estado_provincia")
    private String estadoProvincia;

    // ✅ Cambiado a Double (objeto) para permitir null
    @SerializedName("latitud")
    private Double latitud;

    // ✅ Cambiado a Double (objeto) para permitir null
    @SerializedName("longitud")
    private Double longitud;

    @SerializedName("imagen_url")
    private String imagenUrl;

    @SerializedName("precio_basico")
    private double precioBasico;

    @SerializedName("precio_estandar")
    private double precioEstandar;

    @SerializedName("precio_premium")
    private double precioPremium;

    @SerializedName("estado_activo")
    private String estadoActivo;

    // Constructor vacío (requerido por Gson)
    public Salon() {}

    // Constructor completo
    public Salon(int idSalon, String nombre, String descripcion,
                 int capacidadMinima, int capacidadMaxima, String direccion,
                 String colonia, String ciudad, String estadoProvincia,
                 Double latitud, Double longitud, String imagenUrl,
                 double precioBasico, double precioEstandar, double precioPremium,
                 String estadoActivo) {
        this.idSalon = idSalon;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.capacidadMinima = capacidadMinima;
        this.capacidadMaxima = capacidadMaxima;
        this.direccion = direccion;
        this.colonia = colonia;
        this.ciudad = ciudad;
        this.estadoProvincia = estadoProvincia;
        this.latitud = latitud;
        this.longitud = longitud;
        this.imagenUrl = imagenUrl;
        this.precioBasico = precioBasico;
        this.precioEstandar = precioEstandar;
        this.precioPremium = precioPremium;
        this.estadoActivo = estadoActivo;
    }

    // Getters
    public int getIdSalon() {
        return idSalon;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCapacidadMinima() {
        return capacidadMinima;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getColonia() {
        return colonia;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getEstadoProvincia() {
        return estadoProvincia;
    }

    // ✅ Retorna Double (puede ser null)
    public Double getLatitud() {
        return latitud;
    }

    // ✅ Retorna Double (puede ser null)
    public Double getLongitud() {
        return longitud;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public double getPrecioBasico() {
        return precioBasico;
    }

    public double getPrecioEstandar() {
        return precioEstandar;
    }

    public double getPrecioPremium() {
        return precioPremium;
    }

    public String getEstadoActivo() {
        return estadoActivo;
    }

    // Setters
    public void setIdSalon(int idSalon) {
        this.idSalon = idSalon;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setCapacidadMinima(int capacidadMinima) {
        this.capacidadMinima = capacidadMinima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setColonia(String colonia) {
        this.colonia = colonia;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public void setEstadoProvincia(String estadoProvincia) {
        this.estadoProvincia = estadoProvincia;
    }

    public void setLatitud(Double latitud) {
        this.latitud = latitud;
    }

    public void setLongitud(Double longitud) {
        this.longitud = longitud;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public void setPrecioBasico(double precioBasico) {
        this.precioBasico = precioBasico;
    }

    public void setPrecioEstandar(double precioEstandar) {
        this.precioEstandar = precioEstandar;
    }

    public void setPrecioPremium(double precioPremium) {
        this.precioPremium = precioPremium;
    }

    public void setEstadoActivo(String estadoActivo) {
        this.estadoActivo = estadoActivo;
    }

    // ✅ Método auxiliar para validar coordenadas
    public boolean tieneCoordenadasValidas() {
        return latitud != null && longitud != null && latitud != 0.0 && longitud != 0.0;
    }

    @Override
    public String toString() {
        return "Salon{" +
                "idSalon=" + idSalon +
                ", nombre='" + nombre + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", capacidadMaxima=" + capacidadMaxima +
                '}';
    }
}

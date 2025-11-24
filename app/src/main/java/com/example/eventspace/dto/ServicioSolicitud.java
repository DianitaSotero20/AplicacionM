package com.example.eventspace.dto;

import com.google.gson.annotations.SerializedName;

public class ServicioSolicitud {

    @SerializedName("id_servicio_adicional")  // ✅ Nombre correcto que espera la API
    private int idServicioAdicional;

    @SerializedName("cantidad")
    private int cantidad;

    // Constructor con solo ID (cantidad por defecto = 1)
    public ServicioSolicitud(int idServicioAdicional) {
        this.idServicioAdicional = idServicioAdicional;
        this.cantidad = 1;
    }

    // Constructor completo
    public ServicioSolicitud(int idServicioAdicional, int cantidad) {
        this.idServicioAdicional = idServicioAdicional;
        this.cantidad = cantidad;
    }

    // Getters y Setters
    public int getIdServicioAdicional() {
        return idServicioAdicional;
    }

    public void setIdServicioAdicional(int idServicioAdicional) {
        this.idServicioAdicional = idServicioAdicional;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}

package com.example.eventspace.dto;

public class Paquete {
    private int id_paquete;
    private int id_salon;
    private String nombre_paquete; // basico, estandar, premium
    private double precio;
    private String servicios_incluidos;

    public Paquete() {}

    public Paquete(int idPaquete, int idSalon, String nombrePaquete,
                   double precio, String serviciosIncluidos) {
        this.id_paquete = idPaquete;
        this.id_salon = idSalon;
        this.nombre_paquete = nombrePaquete;
        this.precio = precio;
        this.servicios_incluidos = serviciosIncluidos;
    }

    // Getters
    public int getIdPaquete() { return id_paquete; }
    public int getIdSalon() { return id_salon; }
    public String getNombrePaquete() { return nombre_paquete; }
    public double getPrecio() { return precio; }
    public String getServiciosIncluidos() { return servicios_incluidos; }

    // Setters
    public void setIdPaquete(int idPaquete) { this.id_paquete = idPaquete; }
    public void setIdSalon(int idSalon) { this.id_salon = idSalon; }
    public void setNombrePaquete(String nombrePaquete) { this.nombre_paquete = nombrePaquete; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setServiciosIncluidos(String serviciosIncluidos) {
        this.servicios_incluidos = serviciosIncluidos;
    }
}


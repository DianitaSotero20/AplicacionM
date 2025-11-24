package com.example.eventspace.dto;


public class ServicioAdicional {
    private int id_servicio_adicional;
    private String nombre_servicio;
    private String descripcion;
    private double precio;

    public ServicioAdicional() {}

    public ServicioAdicional(int idServicioAdicional, String nombreServicio,
                             String descripcion, double precio) {
        this.id_servicio_adicional = idServicioAdicional;
        this.nombre_servicio = nombreServicio;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    // Getters
    public int getIdServicioAdicional() { return id_servicio_adicional; }
    public String getNombreServicio() { return nombre_servicio; }
    public String getDescripcion() { return descripcion; }
    public double getPrecio() { return precio; }

    // Setters
    public void setIdServicioAdicional(int idServicioAdicional) {
        this.id_servicio_adicional = idServicioAdicional;
    }
    public void setNombreServicio(String nombreServicio) {
        this.nombre_servicio = nombreServicio;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ServicioAdicional that = (ServicioAdicional) obj;
        return id_servicio_adicional == that.id_servicio_adicional;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id_servicio_adicional);
    }
}


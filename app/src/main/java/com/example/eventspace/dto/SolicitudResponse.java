package com.example.eventspace.dto;

public class SolicitudResponse {
    private int id_solicitud;
    private int id_usuario;
    private int id_salon;
    private String salon_nombre;
    private String imagen_url;
    private String fecha_evento;
    private String hora_inicio;
    private String hora_fin;
    private String tipo_evento;
    private int numero_invitados;
    private String nombre_paquete;
    private double precio_total;
    private String estado;
    private String created_at;
    private String updated_at;

    // ✅ Getters completos
    public int getIdSolicitud() {
        return id_solicitud;
    }

    public int getIdUsuario() {
        return id_usuario;
    }

    public int getIdSalon() {
        return id_salon;
    }

    public String getSalonNombre() {
        return salon_nombre;
    }

    public String getImagenUrl() {
        return imagen_url;
    }

    public String getFechaEvento() {
        return fecha_evento;
    }

    public String getHoraInicio() {
        return hora_inicio;
    }

    public String getHoraFin() {
        return hora_fin;
    }

    public String getTipoEvento() {
        return tipo_evento;
    }

    public int getNumeroInvitados() {
        return numero_invitados;
    }

    public String getNombrePaquete() {
        return nombre_paquete;
    }

    public double getPrecioTotal() {
        return precio_total;
    }

    public String getEstado() {
        return estado;
    }

    public String getCreatedAt() {
        return created_at;
    }

    public String getUpdatedAt() {
        return updated_at;
    }

    // ✅ Setters completos
    public void setIdSolicitud(int id_solicitud) {
        this.id_solicitud = id_solicitud;
    }

    public void setIdUsuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public void setIdSalon(int id_salon) {
        this.id_salon = id_salon;
    }

    public void setSalonNombre(String salon_nombre) {
        this.salon_nombre = salon_nombre;
    }

    public void setImagenUrl(String imagen_url) {
        this.imagen_url = imagen_url;
    }

    public void setFechaEvento(String fecha_evento) {
        this.fecha_evento = fecha_evento;
    }

    public void setHoraInicio(String hora_inicio) {
        this.hora_inicio = hora_inicio;
    }

    public void setHoraFin(String hora_fin) {
        this.hora_fin = hora_fin;
    }

    public void setTipoEvento(String tipo_evento) {
        this.tipo_evento = tipo_evento;
    }

    public void setNumeroInvitados(int numero_invitados) {
        this.numero_invitados = numero_invitados;
    }

    public void setNombrePaquete(String nombre_paquete) {
        this.nombre_paquete = nombre_paquete;
    }

    public void setPrecioTotal(double precio_total) {
        this.precio_total = precio_total;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setCreatedAt(String created_at) {
        this.created_at = created_at;
    }

    public void setUpdatedAt(String updated_at) {
        this.updated_at = updated_at;
    }
}

package com.example.eventspace.dto;


public class Solicitud {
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
    private int id_paquete;
    private String nombre_paquete;
    private double precio_total;
    private String estado; // pendiente, confirmada, cancelada
    private String fecha_creacion;

    public Solicitud() {}

    public Solicitud(int idSolicitud, int idUsuario, int idSalon,
                     String salonNombre, String imagenUrl, String fechaEvento,
                     String horaInicio, String horaFin, String tipoEvento,
                     int numeroInvitados, int idPaquete, String nombrePaquete,
                     double precioTotal, String estado, String fechaCreacion) {
        this.id_solicitud = idSolicitud;
        this.id_usuario = idUsuario;
        this.id_salon = idSalon;
        this.salon_nombre = salonNombre;
        this.imagen_url = imagenUrl;
        this.fecha_evento = fechaEvento;
        this.hora_inicio = horaInicio;
        this.hora_fin = horaFin;
        this.tipo_evento = tipoEvento;
        this.numero_invitados = numeroInvitados;
        this.id_paquete = idPaquete;
        this.nombre_paquete = nombrePaquete;
        this.precio_total = precioTotal;
        this.estado = estado;
        this.fecha_creacion = fechaCreacion;
    }

    // Getters
    public int getIdSolicitud() { return id_solicitud; }
    public int getIdUsuario() { return id_usuario; }
    public int getIdSalon() { return id_salon; }
    public String getSalonNombre() { return salon_nombre; }
    public String getImagenUrl() { return imagen_url; }
    public String getFechaEvento() { return fecha_evento; }
    public String getHoraInicio() { return hora_inicio; }
    public String getHoraFin() { return hora_fin; }
    public String getTipoEvento() { return tipo_evento; }
    public int getNumeroInvitados() { return numero_invitados; }
    public int getIdPaquete() { return id_paquete; }
    public String getNombrePaquete() { return nombre_paquete; }
    public double getPrecioTotal() { return precio_total; }
    public String getEstado() { return estado; }
    public String getFechaCreacion() { return fecha_creacion; }

    // Setters
    public void setIdSolicitud(int idSolicitud) { this.id_solicitud = idSolicitud; }
    public void setIdUsuario(int idUsuario) { this.id_usuario = idUsuario; }
    public void setIdSalon(int idSalon) { this.id_salon = idSalon; }
    public void setSalonNombre(String salonNombre) { this.salon_nombre = salonNombre; }
    public void setImagenUrl(String imagenUrl) { this.imagen_url = imagenUrl; }
    public void setFechaEvento(String fechaEvento) { this.fecha_evento = fechaEvento; }
    public void setHoraInicio(String horaInicio) { this.hora_inicio = horaInicio; }
    public void setHoraFin(String horaFin) { this.hora_fin = horaFin; }
    public void setTipoEvento(String tipoEvento) { this.tipo_evento = tipoEvento; }
    public void setNumeroInvitados(int numeroInvitados) { this.numero_invitados = numeroInvitados; }
    public void setIdPaquete(int idPaquete) { this.id_paquete = idPaquete; }
    public void setNombrePaquete(String nombrePaquete) { this.nombre_paquete = nombrePaquete; }
    public void setPrecioTotal(double precioTotal) { this.precio_total = precioTotal; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setFechaCreacion(String fechaCreacion) { this.fecha_creacion = fechaCreacion; }
}


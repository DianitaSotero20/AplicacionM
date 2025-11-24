package com.example.eventspace.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class SolicitudCreate {

    @SerializedName("id_salon")
    private int idSalon;

    @SerializedName("fecha_evento")
    private String fechaEvento;

    @SerializedName("hora_inicio")
    private String horaInicio;

    @SerializedName("hora_fin")
    private String horaFin;

    @SerializedName("tipo_evento")
    private String tipoEvento;

    @SerializedName("numero_invitados")
    private int numeroInvitados;

    @SerializedName("id_paquete")
    private int idPaquete;

    @SerializedName("servicios_adicionales")
    private List<ServicioSolicitud> serviciosAdicionales;

    // Constructor
    public SolicitudCreate(int idSalon, String fechaEvento, String horaInicio,
                           String horaFin, String tipoEvento, int numeroInvitados,
                           int idPaquete, List<ServicioSolicitud> serviciosAdicionales) {
        this.idSalon = idSalon;
        this.fechaEvento = fechaEvento;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.tipoEvento = tipoEvento;
        this.numeroInvitados = numeroInvitados;
        this.idPaquete = idPaquete;
        this.serviciosAdicionales = serviciosAdicionales;
    }

    // Getters y Setters
    public int getIdSalon() {
        return idSalon;
    }

    public String getFechaEvento() {
        return fechaEvento;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public String getTipoEvento() {
        return tipoEvento;
    }

    public int getNumeroInvitados() {
        return numeroInvitados;
    }

    public int getIdPaquete() {
        return idPaquete;
    }

    public List<ServicioSolicitud> getServiciosAdicionales() {
        return serviciosAdicionales;
    }
}

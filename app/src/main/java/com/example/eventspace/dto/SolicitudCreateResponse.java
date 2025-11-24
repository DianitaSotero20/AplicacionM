package com.example.eventspace.dto;


public class SolicitudCreateResponse {
    private int id_solicitud;
    private String message;
    private double precio_total;

    public int getIdSolicitud() {
        return id_solicitud;
    }

    public String getMessage() {
        return message;
    }

    public double getPrecioTotal() {
        return precio_total;
    }
}


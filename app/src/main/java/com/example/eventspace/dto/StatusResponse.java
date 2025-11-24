package com.example.eventspace.dto;


public class StatusResponse {
    private String message;
    private String estado_anterior;
    private String estado_nuevo;

    public String getMessage() {
        return message;
    }

    public String getEstadoAnterior() {
        return estado_anterior;
    }

    public String getEstadoNuevo() {
        return estado_nuevo;
    }
}


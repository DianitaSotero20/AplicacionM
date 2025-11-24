package com.example.eventspace.dto;

public class TokenResponse {
    private String access_token;
    private String token_type;
    private int id_usuario;
    private String nombre;

    public String getAccessToken() { return access_token; }
    public String getTokenType() { return token_type; }
    public int getIdUsuario() { return id_usuario; }
    public String getNombre() { return nombre; }
}


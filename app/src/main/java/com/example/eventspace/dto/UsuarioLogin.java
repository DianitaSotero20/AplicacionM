package com.example.eventspace.dto;

public class UsuarioLogin {
    private String correo_electronico;
    private String contraseña;

    public UsuarioLogin(String correoElectronico, String contraseña) {
        this.correo_electronico = correoElectronico;
        this.contraseña = contraseña;
    }

    public String getCorreoElectronico() { return correo_electronico; }
    public String getContraseña() { return contraseña; }
}


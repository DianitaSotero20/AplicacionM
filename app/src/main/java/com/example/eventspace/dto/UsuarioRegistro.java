package com.example.eventspace.dto;

import com.google.gson.annotations.SerializedName;

public class UsuarioRegistro {

    private String nombre;

    @SerializedName("correo_electronico")
    private String email;

    @SerializedName("password")  // ✅ Enviar como "password"
    private String password;

    private String telefono;
    private String tipo_usuario;

    // Constructor
    public UsuarioRegistro(String nombre, String email, String password, String telefono, String tipo_usuario) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.telefono = telefono;
        this.tipo_usuario = tipo_usuario;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getTipo_usuario() {
        return tipo_usuario;
    }
}

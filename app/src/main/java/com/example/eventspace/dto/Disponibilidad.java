package com.example.eventspace.dto;


public class Disponibilidad {
    private String fecha;
    private String estado; // disponible, ocupado
    private String dia_semana;
    private int dia;
    private int mes;
    private int ano;

    public Disponibilidad() {}

    public Disponibilidad(String fecha, String estado, String diaSemana,
                          int dia, int mes, int ano) {
        this.fecha = fecha;
        this.estado = estado;
        this.dia_semana = diaSemana;
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    // Getters
    public String getFecha() { return fecha; }
    public String getEstado() { return estado; }
    public String getDiaSemana() { return dia_semana; }
    public int getDia() { return dia; }
    public int getMes() { return mes; }
    public int getAno() { return ano; }

    // Setters
    public void setFecha(String fecha) { this.fecha = fecha; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setDiaSemana(String diaSemana) { this.dia_semana = diaSemana; }
    public void setDia(int dia) { this.dia = dia; }
    public void setMes(int mes) { this.mes = mes; }
    public void setAno(int ano) { this.ano = ano; }

    // Método de utilidad
    public boolean isDisponible() {
        return "disponible".equalsIgnoreCase(estado);
    }
}


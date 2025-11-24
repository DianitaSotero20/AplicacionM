package com.example.eventspace.api;

import com.example.eventspace.dto.DeleteResponse;
import com.example.eventspace.dto.SolicitudCreate;
import com.example.eventspace.dto.SolicitudCreateResponse;
import com.example.eventspace.dto.SolicitudResponse;
import com.example.eventspace.dto.StatusResponse;
import com.example.eventspace.dto.TokenResponse;
import com.example.eventspace.dto.UsuarioLogin;
import com.example.eventspace.dto.UsuarioRegistro;
import com.example.eventspace.models.Salon;

// IMPORTS QUE FALTABAN
import com.example.eventspace.dto.Paquete;
import com.example.eventspace.dto.Disponibilidad;
import com.example.eventspace.dto.ServicioAdicional;
import com.example.eventspace.dto.Solicitud;

import retrofit2.Call;
import retrofit2.http.*;
import java.util.List;

public interface ApiService {
    @POST("auth/registrar")
    Call<TokenResponse> registrarUsuario(@Body UsuarioRegistro usuario);

    @POST("auth/login")
    Call<TokenResponse> loginUsuario(@Body UsuarioLogin credenciales);

    @GET("salones")
    Call<List<Salon>> obtenerSalones();

    @GET("salones/{id_salon}")
    Call<Salon> obtenerSalonDetalle(@Path("id_salon") int idSalon);

    @GET("salones/capacidad/{numero_invitados}")
    Call<List<Salon>> buscarSalonesPorCapacidad(@Path("numero_invitados") int numeroInvitados);

    // Paquetes
    @GET("salones/{id_salon}/paquetes")
    Call<List<Paquete>> obtenerPaquetesSalon(@Path("id_salon") int idSalon);

    // Disponibilidad
    @GET("salones/{id_salon}/disponibilidad/{mes}/{ano}")
    Call<List<Disponibilidad>> obtenerDisponibilidadMes(
            @Path("id_salon") int idSalon,
            @Path("mes") int mes,
            @Path("ano") int ano
    );

    @GET("salones/{id_salon}/proximas-fechas/{dias}")
    Call<List<Disponibilidad>> obtenerProximasFechas(
            @Path("id_salon") int idSalon,
            @Path("dias") int dias
    );

    // Servicios Adicionales
    @GET("servicios")
    Call<List<ServicioAdicional>> obtenerServicios();

    // Solicitudes
    @POST("solicitudes")
    Call<SolicitudCreateResponse> crearSolicitud(
            @Body SolicitudCreate solicitud,
            @Header("Authorization") String token
    );

    // ✅ CAMBIAR DE Solicitud A SolicitudResponse
    @GET("mis-solicitudes")
    Call<List<SolicitudResponse>> obtenerMisSolicitudes(@Header("Authorization") String token);

    // ✅ CAMBIAR DE Solicitud A SolicitudResponse
    @GET("solicitudes/{id_solicitud}")
    Call<SolicitudResponse> obtenerDetalleSolicitud(
            @Path("id_solicitud") int idSolicitud,
            @Header("Authorization") String token
    );

    @PATCH("solicitudes/{id_solicitud}/estado")
    Call<StatusResponse> actualizarEstadoSolicitud(
            @Path("id_solicitud") int idSolicitud,
            @Query("estado") String estado,
            @Header("Authorization") String token
    );

    @DELETE("solicitudes/{id_solicitud}")
    Call<DeleteResponse> eliminarSolicitud(
            @Path("id_solicitud") int idSolicitud,
            @Header("Authorization") String token
    );
}

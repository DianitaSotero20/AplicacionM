package com.example.eventspace.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.eventspace.R;
import com.example.eventspace.adapters.BookingAdapter;
import com.example.eventspace.dto.StatusResponse;
import com.example.eventspace.api.ApiClient;
import com.example.eventspace.api.ApiService;
import com.example.eventspace.dto.Solicitud;
import com.example.eventspace.dto.SolicitudResponse;
import com.example.eventspace.utils.SharedPreferencesUtil;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.ArrayList;
import java.util.List;

public class MyBookingsActivity extends AppCompatActivity {

    private static final String TAG = "MyBookingsActivity";

    private RecyclerView rvSolicitudes;
    private BookingAdapter bookingAdapter;
    private ApiService apiService;
    private SharedPreferencesUtil preferencesUtil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        initializeViews();
        cargarMisSolicitudes();
    }

    private void initializeViews() {
        rvSolicitudes = findViewById(R.id.rvSolicitudes);
        rvSolicitudes.setLayoutManager(new LinearLayoutManager(this));

        apiService = ApiClient.getClient().create(ApiService.class);
        preferencesUtil = new SharedPreferencesUtil(this);
    }

    private void cargarMisSolicitudes() {
        String token = "Bearer " + preferencesUtil.obtenerToken();

        // ✅ CAMBIAR A SolicitudResponse
        apiService.obtenerMisSolicitudes(token)
                .enqueue(new Callback<List<SolicitudResponse>>() {
                    @Override
                    public void onResponse(Call<List<SolicitudResponse>> call,
                                           Response<List<SolicitudResponse>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            List<SolicitudResponse> solicitudesResponse = response.body();

                            // Convertir SolicitudResponse a Solicitud para el adapter
                            List<Solicitud> solicitudes = new ArrayList<>();
                            for (SolicitudResponse sr : solicitudesResponse) {
                                Solicitud s = new Solicitud();
                                s.setIdSolicitud(sr.getIdSolicitud());
                                s.setSalonNombre(sr.getSalonNombre());  // ✅ Ahora existe
                                s.setImagenUrl(sr.getImagenUrl());      // ✅ Ahora existe
                                s.setFechaEvento(sr.getFechaEvento());  // ✅ Ahora existe
                                s.setPrecioTotal(sr.getPrecioTotal());
                                s.setEstado(sr.getEstado());            // ✅ Ahora existe
                                solicitudes.add(s);
                            }

                            // Configurar adapter con listeners
                            bookingAdapter = new BookingAdapter(solicitudes,
                                    new BookingAdapter.OnBookingActionListener() {
                                        @Override
                                        public void onVerDetalles(Solicitud solicitud) {
                                            Log.d(TAG, "Ver detalles: " + solicitud.getIdSolicitud());
                                            Intent intent = new Intent(
                                                    MyBookingsActivity.this,
                                                    BookingDetailActivity.class
                                            );
                                            intent.putExtra("id_solicitud", solicitud.getIdSolicitud());
                                            startActivity(intent);
                                        }

                                        @Override
                                        public void onCancelar(int idSolicitud) {
                                            Log.d(TAG, "Cancelar: " + idSolicitud);
                                            cancelarSolicitud(idSolicitud);
                                        }
                                    }
                            );

                            rvSolicitudes.setAdapter(bookingAdapter);

                        } else {
                            Toast.makeText(MyBookingsActivity.this,
                                    "Error al cargar solicitudes",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<List<SolicitudResponse>> call, Throwable t) {
                        Toast.makeText(MyBookingsActivity.this,
                                "Error de conexión: " + t.getMessage(),
                                Toast.LENGTH_SHORT).show();
                        Log.e(TAG, "Error: " + t.getMessage());
                    }
                });
    }

    private void cancelarSolicitud(int idSolicitud) {
        String token = "Bearer " + preferencesUtil.obtenerToken();

        apiService.actualizarEstadoSolicitud(idSolicitud, "cancelada", token)
                .enqueue(new Callback<StatusResponse>() {  // ✅ CAMBIAR Void POR StatusResponse
                    @Override
                    public void onResponse(Call<StatusResponse> call, Response<StatusResponse> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(MyBookingsActivity.this,
                                    "Solicitud cancelada",
                                    Toast.LENGTH_SHORT).show();
                            cargarMisSolicitudes();
                        } else {
                            Toast.makeText(MyBookingsActivity.this,
                                    "Error al cancelar",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<StatusResponse> call, Throwable t) {
                        Toast.makeText(MyBookingsActivity.this,
                                "Error de conexión",
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

}

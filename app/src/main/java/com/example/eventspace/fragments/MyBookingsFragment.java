package com.example.eventspace.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.eventspace.R;
import com.example.eventspace.activities.BookingDetailActivity;
import com.example.eventspace.adapters.BookingAdapter;
import com.example.eventspace.api.ApiClient;
import com.example.eventspace.api.ApiService;
import com.example.eventspace.dto.Solicitud;
import com.example.eventspace.dto.SolicitudResponse;
import com.example.eventspace.dto.StatusResponse;
import com.example.eventspace.utils.SharedPreferencesUtil;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.ArrayList;
import java.util.List;

public class MyBookingsFragment extends Fragment {

    private static final String TAG = "MyBookingsFragment";
    private RecyclerView rvMisSolicitudes;
    private BookingAdapter adapter;
    private ApiService apiService;
    private SharedPreferencesUtil preferencesUtil;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_my_bookings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initializeViews(view);
        cargarMisSolicitudes();
    }

    private void initializeViews(View view) {
        rvMisSolicitudes = view.findViewById(R.id.rvMisSolicitudes);
        rvMisSolicitudes.setLayoutManager(new LinearLayoutManager(getContext()));

        apiService = ApiClient.getClient().create(ApiService.class);
        preferencesUtil = new SharedPreferencesUtil(requireContext());
    }

    private void cargarMisSolicitudes() {
        String token = "Bearer " + preferencesUtil.obtenerToken();

        apiService.obtenerMisSolicitudes(token)
                .enqueue(new Callback<List<SolicitudResponse>>() {
                    @Override
                    public void onResponse(Call<List<SolicitudResponse>> call,
                                           Response<List<SolicitudResponse>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            List<SolicitudResponse> solicitudesResponse = response.body();

                            // Convertir a Solicitud
                            List<Solicitud> solicitudes = new ArrayList<>();
                            for (SolicitudResponse sr : solicitudesResponse) {
                                Solicitud s = new Solicitud();
                                s.setIdSolicitud(sr.getIdSolicitud());
                                s.setSalonNombre(sr.getSalonNombre());
                                s.setImagenUrl(sr.getImagenUrl());
                                s.setFechaEvento(sr.getFechaEvento());
                                s.setPrecioTotal(sr.getPrecioTotal());
                                s.setEstado(sr.getEstado());
                                solicitudes.add(s);
                            }

                            // Configurar adapter
                            adapter = new BookingAdapter(solicitudes,
                                    new BookingAdapter.OnBookingActionListener() {
                                        @Override
                                        public void onVerDetalles(Solicitud solicitud) {
                                            Intent intent = new Intent(
                                                    getActivity(),
                                                    BookingDetailActivity.class
                                            );
                                            intent.putExtra("id_solicitud", solicitud.getIdSolicitud());
                                            startActivity(intent);
                                        }

                                        @Override
                                        public void onCancelar(int idSolicitud) {
                                            cancelarSolicitud(idSolicitud);
                                        }
                                    }
                            );

                            rvMisSolicitudes.setAdapter(adapter);
                        } else {
                            Toast.makeText(getContext(),
                                    "Error al cargar solicitudes",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<List<SolicitudResponse>> call, Throwable t) {
                        Toast.makeText(getContext(),
                                "Error: " + t.getMessage(),
                                Toast.LENGTH_SHORT).show();
                        Log.e(TAG, "Error: " + t.getMessage());
                    }
                });
    }

    private void cancelarSolicitud(int idSolicitud) {
        String token = "Bearer " + preferencesUtil.obtenerToken();

        apiService.actualizarEstadoSolicitud(idSolicitud, "cancelada", token)
                .enqueue(new Callback<StatusResponse>() {
                    @Override
                    public void onResponse(Call<StatusResponse> call, Response<StatusResponse> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(getContext(),
                                    "Solicitud cancelada",
                                    Toast.LENGTH_SHORT).show();
                            cargarMisSolicitudes();
                        } else {
                            Toast.makeText(getContext(),
                                    "Error al cancelar",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<StatusResponse> call, Throwable t) {
                        Toast.makeText(getContext(),
                                "Error de conexión",
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }
}

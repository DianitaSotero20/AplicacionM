package com.example.eventspace.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.eventspace.R;
import com.example.eventspace.activities.SalonDetailActivity;
import com.example.eventspace.adapters.SalonAdapter;
import com.example.eventspace.api.ApiClient;
import com.example.eventspace.api.ApiService;
import com.example.eventspace.models.Salon;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.List;

public class HomeFragment extends Fragment implements SalonAdapter.OnSalonClickListener {

    private EditText etBuscar;
    private Button btnFiltrar;
    private RecyclerView rvSalones;
    private SalonAdapter adapter;
    private ApiService apiService;
    private List<Salon> listaSalones;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initializeViews(view);
        obtenerSalones();
    }

    private void initializeViews(View view) {
        etBuscar = view.findViewById(R.id.etBuscar);
        btnFiltrar = view.findViewById(R.id.btnFiltrar);
        rvSalones = view.findViewById(R.id.rvSalones);

        rvSalones.setLayoutManager(new LinearLayoutManager(getContext()));

        apiService = ApiClient.getClient().create(ApiService.class);

        btnFiltrar.setOnClickListener(v -> mostrarFiltros());

        // Búsqueda en tiempo real (opcional)
        etBuscar.setOnEditorActionListener((v, actionId, event) -> {
            buscarSalones();
            return true;
        });
    }

    private void obtenerSalones() {
        apiService.obtenerSalones().enqueue(new Callback<List<Salon>>() {
            @Override
            public void onResponse(Call<List<Salon>> call, Response<List<Salon>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    listaSalones = response.body();
                    adapter = new SalonAdapter(listaSalones, HomeFragment.this);
                    rvSalones.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<Salon>> call, Throwable t) {
                Toast.makeText(getContext(), "Error al cargar salones", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void buscarSalones() {
        String termino = etBuscar.getText().toString().trim();
        if (termino.isEmpty()) {
            obtenerSalones();
            return;
        }

        // Filtrar localmente
        List<Salon> resultados = new java.util.ArrayList<>();
        for (Salon salon : listaSalones) {
            if (salon.getNombre().toLowerCase().contains(termino.toLowerCase()) ||
                    salon.getDescripcion().toLowerCase().contains(termino.toLowerCase()) ||
                    salon.getCiudad().toLowerCase().contains(termino.toLowerCase())) {
                resultados.add(salon);
            }
        }

        adapter = new SalonAdapter(resultados, this);
        rvSalones.setAdapter(adapter);
    }

    private void mostrarFiltros() {
        // Aquí puedes implementar un diálogo con filtros más específicos
        // Por ejemplo: capacidad mínima/máxima, rango de precio, ubicación, etc.
        Toast.makeText(getContext(), "Filtros disponibles próximamente", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onSalonClick(Salon salon) {
        Intent intent = new Intent(getContext(), SalonDetailActivity.class);
        intent.putExtra("id_salon", salon.getIdSalon());
        startActivity(intent);
    }
}

package com.example.eventspace.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.eventspace.R;
import com.example.eventspace.adapters.PackageAdapter;
import com.example.eventspace.api.ApiClient;
import com.example.eventspace.api.ApiService;
import com.example.eventspace.dto.Paquete;
import com.example.eventspace.models.Salon;

import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SalonDetailActivity extends AppCompatActivity {

    private static final String TAG = "SalonDetailActivity";

    private ImageView ivSalon;
    private TextView tvNombreSalon, tvDescripcion, tvCapacidadMin, tvCapacidadMax, tvUbicacion;
    private RecyclerView rvPaquetes;
    private MapView mapView;
    private Button btnReservar;

    private ApiService apiService;
    private int idSalon;
    private Salon salon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ✅ Importante para osmdroid: define user-agent de la app
        Configuration.getInstance().setUserAgentValue(getPackageName());

        setContentView(R.layout.activity_salon_detail);

        // ✅ Obtener ID del salón del Intent
        idSalon = getIntent().getIntExtra("id_salon", -1);
        if (idSalon == -1) {
            Toast.makeText(this, "Error: ID de salón inválido", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initializeViews();
        obtenerDetallesSalon();
        obtenerPaquetesSalon();
    }

    private void initializeViews() {
        ivSalon = findViewById(R.id.ivSalon);
        tvNombreSalon = findViewById(R.id.tvNombreSalon);
        tvDescripcion = findViewById(R.id.tvDescripcion);
        tvCapacidadMin = findViewById(R.id.tvCapacidadMin);
        tvCapacidadMax = findViewById(R.id.tvCapacidadMax);
        tvUbicacion = findViewById(R.id.tvUbicacion);
        rvPaquetes = findViewById(R.id.rvPaquetes);
        mapView = findViewById(R.id.mapView);
        btnReservar = findViewById(R.id.btnReservar);

        apiService = ApiClient.getClient().create(ApiService.class);

        // ✅ Configurar RecyclerView para paquetes
        rvPaquetes.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

        // ✅ Configurar mapa solo si existe en el layout
        if (mapView != null) {
            mapView.setTileSource(TileSourceFactory.MAPNIK);
            mapView.setMultiTouchControls(true);
        } else {
            Log.e(TAG, "MapView no encontrado en el layout");
        }

        // ✅ Listener del botón reservar
        btnReservar.setOnClickListener(v -> {
            if (salon != null) {
                Intent intent = new Intent(this, CalendarBookingActivity.class);
                intent.putExtra("id_salon", idSalon);
                intent.putExtra("nombre_salon", salon.getNombre());
                startActivity(intent);
            } else {
                Toast.makeText(this, "Cargando información del salón...", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void centrarMapa(double lat, double lon, String titulo) {
        // ✅ Validar que el mapa exista
        if (mapView == null) {
            Log.w(TAG, "MapView es null, no se puede centrar el mapa");
            return;
        }

        // ✅ Validar coordenadas válidas
        if (lat == 0 && lon == 0) {
            Toast.makeText(this, "Ubicación no disponible", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            GeoPoint point = new GeoPoint(lat, lon);
            IMapController controller = mapView.getController();
            controller.setZoom(15.0);
            controller.setCenter(point);

            // Limpiar marcadores anteriores
            mapView.getOverlays().clear();

            // Agregar marcador en la ubicación
            Marker marker = new Marker(mapView);
            marker.setPosition(point);
            marker.setTitle(titulo);
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
            mapView.getOverlays().add(marker);

            mapView.invalidate();
        } catch (Exception e) {
            Log.e(TAG, "Error al centrar mapa: " + e.getMessage());
            Toast.makeText(this, "Error al mostrar ubicación", Toast.LENGTH_SHORT).show();
        }
    }

    private void obtenerDetallesSalon() {
        apiService.obtenerSalonDetalle(idSalon).enqueue(new Callback<Salon>() {
            @Override
            public void onResponse(Call<Salon> call, Response<Salon> response) {
                if (response.isSuccessful() && response.body() != null) {
                    salon = response.body();

                    // Cargar imagen con Glide
                    if (salon.getImagenUrl() != null && !salon.getImagenUrl().isEmpty()) {
                        Glide.with(SalonDetailActivity.this)
                                .load(salon.getImagenUrl())
                                .placeholder(R.drawable.ic_salon)
                                .error(R.drawable.ic_salon)
                                .into(ivSalon);
                    }

                    // Mostrar información del salón
                    tvNombreSalon.setText(salon.getNombre());
                    tvDescripcion.setText(salon.getDescripcion() != null ?
                            salon.getDescripcion() : "Sin descripción");
                    tvCapacidadMin.setText("Mínima: " + salon.getCapacidadMinima() + " personas");
                    tvCapacidadMax.setText("Máxima: " + salon.getCapacidadMaxima() + " personas");

                    // Mostrar ubicación
                    String ubicacion = salon.getDireccion();
                    if (salon.getColonia() != null) {
                        ubicacion += ", " + salon.getColonia();
                    }
                    if (salon.getCiudad() != null) {
                        ubicacion += ", " + salon.getCiudad();
                    }
                    tvUbicacion.setText(ubicacion);

                    // ✅ Centrar mapa con validación de coordenadas
                    if (salon.getLatitud() != null && salon.getLongitud() != null) {
                        centrarMapa(salon.getLatitud(), salon.getLongitud(), salon.getNombre());
                    } else {
                        Log.w(TAG, "Coordenadas no disponibles para el salón");
                    }
                } else {
                    Toast.makeText(SalonDetailActivity.this,
                            "Error al cargar detalles del salón",
                            Toast.LENGTH_SHORT).show();
                    Log.e(TAG, "Error en respuesta: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<Salon> call, Throwable t) {
                Toast.makeText(SalonDetailActivity.this,
                        "Error de conexión: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Error de red: " + t.getMessage());
            }
        });
    }

    private void obtenerPaquetesSalon() {
        apiService.obtenerPaquetesSalon(idSalon).enqueue(new Callback<List<Paquete>>() {
            @Override
            public void onResponse(Call<List<Paquete>> call, Response<List<Paquete>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Paquete> paquetes = response.body();
                    if (!paquetes.isEmpty()) {
                        rvPaquetes.setAdapter(new PackageAdapter(paquetes));
                    } else {
                        Toast.makeText(SalonDetailActivity.this,
                                "No hay paquetes disponibles",
                                Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(SalonDetailActivity.this,
                            "Error al cargar paquetes",
                            Toast.LENGTH_SHORT).show();
                    Log.e(TAG, "Error al cargar paquetes: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Paquete>> call, Throwable t) {
                Toast.makeText(SalonDetailActivity.this,
                        "Error de conexión al cargar paquetes",
                        Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Error de red paquetes: " + t.getMessage());
            }
        });
    }

    // ✅ Ciclo de vida del MapView con validaciones
    @Override
    protected void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override
    protected void onPause() {
        if (mapView != null) {
            mapView.onPause();
        }
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        // ✅ CRÍTICO: Validar que mapView no sea null
        if (mapView != null) {
            mapView.onDetach();
        }
        super.onDestroy();
    }
}

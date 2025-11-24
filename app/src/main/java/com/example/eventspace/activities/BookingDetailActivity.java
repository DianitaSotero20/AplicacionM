package com.example.eventspace.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.example.eventspace.R;
import com.example.eventspace.api.ApiClient;
import com.example.eventspace.api.ApiService;
import com.example.eventspace.dto.SolicitudResponse;  // ✅ CAMBIO: De Solicitud a SolicitudResponse
import com.example.eventspace.dto.StatusResponse;
import com.example.eventspace.utils.SharedPreferencesUtil;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BookingDetailActivity extends AppCompatActivity {

    private ImageView ivSalon;
    private TextView tvNombreSalon, tvFecha, tvCapacidad, tvPaquete, tvServiciosIncluidos, tvUbicacion;
    private Button btnConfirmar, btnCancelar;
    private ApiService apiService;
    private SharedPreferencesUtil preferencesUtil;

    private int idSolicitud;
    private SolicitudResponse solicitud;  // ✅ CAMBIO: De Solicitud a SolicitudResponse

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_detail);

        idSolicitud = getIntent().getIntExtra("id_solicitud", -1);

        if (idSolicitud == -1) {
            finish();
            return;
        }

        preferencesUtil = new SharedPreferencesUtil(this);
        apiService = ApiClient.getClient().create(ApiService.class);

        initializeViews();
        obtenerDetalleSolicitud();
    }

    private void initializeViews() {
        ivSalon = findViewById(R.id.ivSalon);
        tvNombreSalon = findViewById(R.id.tvNombreSalon);
        tvFecha = findViewById(R.id.tvFecha);
        tvCapacidad = findViewById(R.id.tvCapacidad);
        tvPaquete = findViewById(R.id.tvPaquete);
        tvServiciosIncluidos = findViewById(R.id.tvServiciosIncluidos);
        tvUbicacion = findViewById(R.id.tvUbicacion);
        btnConfirmar = findViewById(R.id.btnConfirmar);
        btnCancelar = findViewById(R.id.btnCancelar);

        btnConfirmar.setOnClickListener(v -> mostrarDialogoConfirmacion());
        btnCancelar.setOnClickListener(v -> mostrarDialogoCancelacion());
    }

    private void obtenerDetalleSolicitud() {
        String token = "Bearer " + preferencesUtil.obtenerToken();

        // ✅ CAMBIO: De Callback<Solicitud> a Callback<SolicitudResponse>
        apiService.obtenerDetalleSolicitud(idSolicitud, token)
                .enqueue(new Callback<SolicitudResponse>() {
                    @Override
                    public void onResponse(Call<SolicitudResponse> call, Response<SolicitudResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            solicitud = response.body();
                            mostrarDetalles();
                        } else {
                            Toast.makeText(BookingDetailActivity.this,
                                    "Error al cargar detalles",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<SolicitudResponse> call, Throwable t) {
                        Toast.makeText(BookingDetailActivity.this,
                                "Error de conexión: " + t.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void mostrarDetalles() {
        // Cargar imagen del salón
        Glide.with(this)
                .load(solicitud.getImagenUrl())
                .into(ivSalon);

        // ✅ Mostrar todos los datos de la solicitud
        tvNombreSalon.setText(solicitud.getSalonNombre());
        tvFecha.setText("Fecha: " + solicitud.getFechaEvento() +
                " | " + solicitud.getHoraInicio() + " - " + solicitud.getHoraFin());
        tvCapacidad.setText("Invitados: " + solicitud.getNumeroInvitados() + " personas");
        tvPaquete.setText("Paquete: " + solicitud.getNombrePaquete() +
                " | Precio: $" + String.format("%,.2f", solicitud.getPrecioTotal()));

        // ✅ Mostrar tipo de evento
        String detalles = "Tipo de Evento: " + solicitud.getTipoEvento() + "\n";
        detalles += "Estado: " + solicitud.getEstado().toUpperCase();
        tvServiciosIncluidos.setText(detalles);

        // Ocultar botones según el estado
        String estado = solicitud.getEstado().toLowerCase();
        if (estado.equals("confirmada") || estado.equals("cancelada")) {
            btnConfirmar.setVisibility(android.view.View.GONE);
            btnCancelar.setVisibility(android.view.View.GONE);
        }
    }

    private void mostrarDialogoConfirmacion() {
        new AlertDialog.Builder(this)
                .setTitle("Confirmar Solicitud")
                .setMessage("¿Estás seguro de confirmar esta solicitud?")
                .setPositiveButton("Confirmar", (dialog, which) -> actualizarEstado("confirmada"))
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void mostrarDialogoCancelacion() {
        new AlertDialog.Builder(this)
                .setTitle("Cancelar Solicitud")
                .setMessage("¿Estás seguro de cancelar esta solicitud?")
                .setPositiveButton("Sí, cancelar", (dialog, which) -> actualizarEstado("cancelada"))
                .setNegativeButton("No", null)
                .show();
    }

    private void actualizarEstado(String nuevoEstado) {
        String token = "Bearer " + preferencesUtil.obtenerToken();

        apiService.actualizarEstadoSolicitud(idSolicitud, nuevoEstado, token)
                .enqueue(new Callback<StatusResponse>() {
                    @Override
                    public void onResponse(Call<StatusResponse> call, Response<StatusResponse> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(BookingDetailActivity.this,
                                    "Estado actualizado a: " + nuevoEstado,
                                    Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(BookingDetailActivity.this,
                                    "Error al actualizar estado",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<StatusResponse> call, Throwable t) {
                        Toast.makeText(BookingDetailActivity.this,
                                "Error de conexión: " + t.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }
}

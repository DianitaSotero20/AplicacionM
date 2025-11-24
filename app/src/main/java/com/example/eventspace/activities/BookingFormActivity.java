package com.example.eventspace.activities;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.eventspace.R;
import com.example.eventspace.adapters.ServiceAdapter;
import com.example.eventspace.api.ApiClient;
import com.example.eventspace.api.ApiService;
import com.example.eventspace.dto.ServicioAdicional;
import com.example.eventspace.dto.SolicitudCreate;
import com.example.eventspace.dto.SolicitudCreateResponse;
import com.example.eventspace.dto.ServicioSolicitud;
import com.example.eventspace.utils.SharedPreferencesUtil;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class BookingFormActivity extends AppCompatActivity {

    private static final String TAG = "BookingFormActivity";

    private TextView tvFechaSeleccionada;
    private Spinner spTipoEvento;
    private EditText etNumeroInvitados, etHoraInicio, etHoraFin;
    private Spinner spPaquete;
    private RecyclerView rvServicios;
    private Button btnEnviarSolicitud;
    private ApiService apiService;
    private SharedPreferencesUtil preferencesUtil;

    private int idSalon;
    private String nombreSalon;
    private String fechaEvento;
    private ServiceAdapter serviceAdapter;
    private List<ServicioAdicional> serviciosSeleccionados = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_form);

        // ✅ CORREGIDO: Obtener con el nombre correcto "fecha_seleccionada"
        idSalon = getIntent().getIntExtra("id_salon", -1);
        nombreSalon = getIntent().getStringExtra("nombre_salon");
        fechaEvento = getIntent().getStringExtra("fecha_seleccionada");

        Log.d(TAG, "Datos recibidos - ID: " + idSalon + ", Salón: " + nombreSalon + ", Fecha: " + fechaEvento);

        if (idSalon == -1 || fechaEvento == null) {
            Toast.makeText(this, "Error: Datos incompletos", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        preferencesUtil = new SharedPreferencesUtil(this);
        initializeViews();
        obtenerServicios();
    }

    private void initializeViews() {
        tvFechaSeleccionada = findViewById(R.id.tvFechaSeleccionada);
        spTipoEvento = findViewById(R.id.spTipoEvento);
        etNumeroInvitados = findViewById(R.id.etNumeroInvitados);
        etHoraInicio = findViewById(R.id.etHoraInicio);
        etHoraFin = findViewById(R.id.etHoraFin);
        spPaquete = findViewById(R.id.spPaquete);
        rvServicios = findViewById(R.id.rvServicios);
        btnEnviarSolicitud = findViewById(R.id.btnEnviarSolicitud);

        apiService = ApiClient.getClient().create(ApiService.class);

        // Mostrar salón y fecha
        tvFechaSeleccionada.setText("Salón: " + nombreSalon + "\nFecha: " + fechaEvento);

        rvServicios.setLayoutManager(new LinearLayoutManager(this));

        // Configurar spinners
        ArrayAdapter<CharSequence> tipoEventoAdapter = ArrayAdapter.createFromResource(
                this, R.array.tipo_evento_array, android.R.layout.simple_spinner_item);
        tipoEventoAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spTipoEvento.setAdapter(tipoEventoAdapter);

        ArrayAdapter<CharSequence> paqueteAdapter = ArrayAdapter.createFromResource(
                this, R.array.paquetes_array, android.R.layout.simple_spinner_item);
        paqueteAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPaquete.setAdapter(paqueteAdapter);

        etHoraInicio.setOnClickListener(v -> mostrarTimePickerInicio());
        etHoraFin.setOnClickListener(v -> mostrarTimePickerFin());

        btnEnviarSolicitud.setOnClickListener(v -> validarYEnviarSolicitud());
    }

    private void mostrarTimePickerInicio() {
        Calendar calendar = Calendar.getInstance();
        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                (view, hourOfDay, minute) -> {
                    // ✅ FORMATO HH:MM:SS para la API
                    String hora = String.format("%02d:%02d:00", hourOfDay, minute);
                    etHoraInicio.setText(hora);
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true // Formato 24 horas
        );
        timePickerDialog.show();
    }

    private void mostrarTimePickerFin() {
        Calendar calendar = Calendar.getInstance();
        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                (view, hourOfDay, minute) -> {
                    // ✅ FORMATO HH:MM:SS para la API
                    String hora = String.format("%02d:%02d:00", hourOfDay, minute);
                    etHoraFin.setText(hora);
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true // Formato 24 horas
        );
        timePickerDialog.show();
    }

    private void obtenerServicios() {
        apiService.obtenerServicios().enqueue(new Callback<List<ServicioAdicional>>() {
            @Override
            public void onResponse(Call<List<ServicioAdicional>> call, Response<List<ServicioAdicional>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<ServicioAdicional> servicios = response.body();
                    serviceAdapter = new ServiceAdapter(servicios, servicio -> {
                        if (serviciosSeleccionados.contains(servicio)) {
                            serviciosSeleccionados.remove(servicio);
                        } else {
                            serviciosSeleccionados.add(servicio);
                        }
                    });
                    rvServicios.setAdapter(serviceAdapter);
                    Log.d(TAG, "Servicios cargados: " + servicios.size());
                } else {
                    Log.e(TAG, "Error al cargar servicios: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<ServicioAdicional>> call, Throwable t) {
                Toast.makeText(BookingFormActivity.this, "Error al cargar servicios", Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Error de red: " + t.getMessage());
            }
        });
    }

    private void validarYEnviarSolicitud() {
        String tipoEvento = spTipoEvento.getSelectedItem().toString();
        String numeroInvitados = etNumeroInvitados.getText().toString().trim();
        String paquete = spPaquete.getSelectedItem().toString();
        String horaInicio = etHoraInicio.getText().toString().trim();
        String horaFin = etHoraFin.getText().toString().trim();

        if (numeroInvitados.isEmpty() || horaInicio.isEmpty() || horaFin.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        int numInvitados = Integer.parseInt(numeroInvitados);
        int idPaquete = obtenerIdPaquete(paquete);

        List<ServicioSolicitud> serviciosSolicitud = new ArrayList<>();
        for (ServicioAdicional servicio : serviciosSeleccionados) {
            serviciosSolicitud.add(new ServicioSolicitud(servicio.getIdServicioAdicional()));
        }

        SolicitudCreate solicitud = new SolicitudCreate(
                idSalon,
                fechaEvento,
                horaInicio,
                horaFin,
                tipoEvento,
                numInvitados,
                idPaquete,
                serviciosSolicitud
        );

        Log.d(TAG, "Enviando solicitud: " + solicitud.toString());
        enviarSolicitud(solicitud);
    }

    private void enviarSolicitud(SolicitudCreate solicitud) {
        String token = "Bearer " + preferencesUtil.obtenerToken();
        apiService.crearSolicitud(solicitud, token).enqueue(new Callback<SolicitudCreateResponse>() {
            @Override
            public void onResponse(Call<SolicitudCreateResponse> call, Response<SolicitudCreateResponse> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(BookingFormActivity.this,
                            "Solicitud enviada exitosamente",
                            Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(BookingFormActivity.this,
                            "Error al enviar la solicitud: " + response.code(),
                            Toast.LENGTH_SHORT).show();
                    Log.e(TAG, "Error: " + response.code() + " - " + response.message());
                }
            }

            @Override
            public void onFailure(Call<SolicitudCreateResponse> call, Throwable t) {
                Toast.makeText(BookingFormActivity.this,
                        "Error de conexión: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Error de red: " + t.getMessage());
            }
        });
    }

    private int obtenerIdPaquete(String nombrePaquete) {
        switch (nombrePaquete) {
            case "Básico": return 1;
            case "Estándar": return 2;
            case "Premium": return 3;
            default: return 1;
        }
    }
}

package com.example.eventspace.activities;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.eventspace.R;
import com.example.eventspace.adapters.ServiceAdapter;
import com.example.eventspace.api.ApiClient;
import com.example.eventspace.api.ApiService;
import com.example.eventspace.dto.Paquete;
import com.example.eventspace.dto.ServicioAdicional;
import com.example.eventspace.dto.ServicioSolicitud;
import com.example.eventspace.dto.SolicitudCreate;
import com.example.eventspace.dto.SolicitudCreateResponse;
import com.example.eventspace.utils.SharedPreferencesUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BookingActivity extends AppCompatActivity {

    private EditText etFecha, etHoraInicio, etHoraFin, etNumeroInvitados;
    private Spinner spPaquete, spTipoEvento;
    private RecyclerView rvServicios;
    private Button btnConfirmarReserva;
    private TextView tvPrecioTotal;

    private ApiService apiService;
    private SharedPreferencesUtil preferencesUtil;

    private int idSalon;
    private String nombreSalon;

    private ServiceAdapter serviceAdapter;
    private final List<ServicioAdicional> serviciosSeleccionados = new ArrayList<>();
    private final List<Paquete> paquetes = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        idSalon = getIntent().getIntExtra("idsalon", -1);
        nombreSalon = getIntent().getStringExtra("nombresalon");
        if (idSalon == -1) {
            finish();
            return;
        }

        preferencesUtil = new SharedPreferencesUtil(this);
        apiService = ApiClient.getClient().create(ApiService.class);

        initializeViews();
        setupPickers();
        setupTipoEventoSpinner();
        cargarPaquetesSalon();
        cargarServicios();

        btnConfirmarReserva.setOnClickListener(v -> crearReserva());
    }

    private void initializeViews() {
        etFecha = findViewById(R.id.etFecha);
        etHoraInicio = findViewById(R.id.etHoraInicio);
        etHoraFin = findViewById(R.id.etHoraFin);
        etNumeroInvitados = findViewById(R.id.etNumeroInvitados);
        spPaquete = findViewById(R.id.spPaquete);
        spTipoEvento = findViewById(R.id.spTipoEvento);
        rvServicios = findViewById(R.id.rvServicios);
        btnConfirmarReserva = findViewById(R.id.btnConfirmarReserva);
        tvPrecioTotal = findViewById(R.id.tvPrecioTotal);

        rvServicios.setLayoutManager(new LinearLayoutManager(this));
    }

    private void setupPickers() {
        etFecha.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            DatePickerDialog dp = new DatePickerDialog(
                    this,
                    (view, year, month, day) -> {
                        String fecha = String.format("%04d-%02d-%02d", year, month + 1, day);
                        etFecha.setText(fecha);
                    },
                    c.get(Calendar.YEAR),
                    c.get(Calendar.MONTH),
                    c.get(Calendar.DAY_OF_MONTH)
            );
            dp.getDatePicker().setMinDate(System.currentTimeMillis());
            dp.show();
        });

        etHoraInicio.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            TimePickerDialog tp = new TimePickerDialog(
                    this,
                    (view, hour, minute) -> etHoraInicio.setText(String.format("%02d:%02d", hour, minute)),
                    c.get(Calendar.HOUR_OF_DAY),
                    c.get(Calendar.MINUTE),
                    true
            );
            tp.show();
        });

        etHoraFin.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            TimePickerDialog tp = new TimePickerDialog(
                    this,
                    (view, hour, minute) -> etHoraFin.setText(String.format("%02d:%02d", hour, minute)),
                    c.get(Calendar.HOUR_OF_DAY),
                    c.get(Calendar.MINUTE),
                    true
            );
            tp.show();
        });
    }

    private void setupTipoEventoSpinner() {
        // Evita depender de arrays.xml aquí; si ya tienes arrays de diseño, puedes reemplazar por R.array.tipo_evento_array
        String[] tipos = new String[]{"Boda", "Cumpleaños", "Graduación", "Otro"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, tipos);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spTipoEvento.setAdapter(adapter);
    }

    private void cargarPaquetesSalon() {
        apiService.obtenerPaquetesSalon(idSalon).enqueue(new Callback<List<Paquete>>() {
            @Override
            public void onResponse(Call<List<Paquete>> call, Response<List<Paquete>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    paquetes.clear();
                    paquetes.addAll(response.body());
                    List<String> nombres = new ArrayList<>();
                    for (Paquete p : paquetes) nombres.add(p.getNombrePaquete());
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(BookingActivity.this, android.R.layout.simple_spinner_item, nombres);
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spPaquete.setAdapter(adapter);
                } else {
                    Toast.makeText(BookingActivity.this, "No se pudieron cargar paquetes", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Paquete>> call, Throwable t) {
                Toast.makeText(BookingActivity.this, "Error de conexión al cargar paquetes", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void cargarServicios() {
        apiService.obtenerServicios().enqueue(new Callback<List<ServicioAdicional>>() {
            @Override
            public void onResponse(Call<List<ServicioAdicional>> call, Response<List<ServicioAdicional>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    serviceAdapter = new ServiceAdapter(response.body(), servicio -> {
                        if (serviciosSeleccionados.contains(servicio)) {
                            serviciosSeleccionados.remove(servicio);
                        } else {
                            serviciosSeleccionados.add(servicio);
                        }
                        // Aquí podrías actualizar tvPrecioTotal si ya tienes regla de precio
                    });
                    rvServicios.setAdapter(serviceAdapter);
                } else {
                    Toast.makeText(BookingActivity.this, "Error al cargar servicios", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<ServicioAdicional>> call, Throwable t) {
                Toast.makeText(BookingActivity.this, "Error de conexión al cargar servicios", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void crearReserva() {
        String fecha = etFecha.getText().toString().trim();
        String horaInicio = etHoraInicio.getText().toString().trim();
        String horaFin = etHoraFin.getText().toString().trim();
        String numeroInvitados = etNumeroInvitados.getText().toString().trim();
        String tipoEvento = spTipoEvento.getSelectedItem() != null ? spTipoEvento.getSelectedItem().toString() : null;

        if (fecha.isEmpty() || horaInicio.isEmpty() || horaFin.isEmpty() || numeroInvitados.isEmpty() || spPaquete.getSelectedItemPosition() == Spinner.INVALID_POSITION) {
            Toast.makeText(this, "Completa todos los campos requeridos", Toast.LENGTH_SHORT).show();
            return;
        }

        int numInv = Integer.parseInt(numeroInvitados);
        int selected = spPaquete.getSelectedItemPosition();
        int idPaquete = paquetes.get(selected).getIdPaquete();

        List<ServicioSolicitud> serviciosDTO = new ArrayList<>();
        for (ServicioAdicional s : serviciosSeleccionados) {
            serviciosDTO.add(new ServicioSolicitud(s.getIdServicioAdicional()));
        }

        SolicitudCreate solicitud = new SolicitudCreate(
                idSalon,              // id_salon
                fecha,                // fecha_evento "YYYY-MM-DD"
                horaInicio,           // hora_inicio "HH:mm"
                horaFin,              // hora_fin "HH:mm"
                tipoEvento,           // tipo_evento
                numInv,               // numero_invitados
                idPaquete,            // id_paquete
                serviciosDTO          // servicios_adicionales
        );

        String token = "Bearer " + preferencesUtil.obtenerToken();
        apiService.crearSolicitud(solicitud, token).enqueue(new Callback<SolicitudCreateResponse>() {
            @Override
            public void onResponse(Call<SolicitudCreateResponse> call, Response<SolicitudCreateResponse> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(BookingActivity.this, "Reserva creada exitosamente", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(BookingActivity.this, "Error al crear la reserva", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<SolicitudCreateResponse> call, Throwable t) {
                Toast.makeText(BookingActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}

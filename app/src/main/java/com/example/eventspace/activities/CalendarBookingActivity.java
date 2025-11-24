package com.example.eventspace.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.example.eventspace.R;
import com.example.eventspace.api.ApiClient;
import com.example.eventspace.api.ApiService;
import com.example.eventspace.dto.Disponibilidad;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CalendarBookingActivity extends AppCompatActivity {

    private static final String TAG = "CalendarBooking";

    private GridLayout calendarGrid;
    private TextView tvMesAnio;
    private ImageButton btnMesAnterior, btnMesSiguiente;

    private ApiService apiService;
    private int idSalon;
    private String nombreSalon;

    // Variables para controlar mes/año actual
    private Calendar currentCalendar;
    private int mesActual;
    private int anioActual;

    // Mapa para guardar disponibilidad por fecha
    private Map<Integer, String> disponibilidadPorDia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendar_booking);

        // Obtener datos del Intent
        idSalon = getIntent().getIntExtra("id_salon", -1);
        nombreSalon = getIntent().getStringExtra("nombre_salon");

        if (idSalon == -1) {
            Toast.makeText(this, "Error: Salón no válido", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initializeViews();
        setupListeners();

        // Iniciar con el mes actual
        currentCalendar = Calendar.getInstance();
        mesActual = currentCalendar.get(Calendar.MONTH) + 1; // Calendar.MONTH es 0-based
        anioActual = currentCalendar.get(Calendar.YEAR);

        cargarDisponibilidad();
    }

    private void initializeViews() {
        calendarGrid = findViewById(R.id.calendarGrid);
        tvMesAnio = findViewById(R.id.tvMesAnio);
        btnMesAnterior = findViewById(R.id.btnMesAnterior);
        btnMesSiguiente = findViewById(R.id.btnMesSiguiente);

        apiService = ApiClient.getClient().create(ApiService.class);
        disponibilidadPorDia = new HashMap<>();
    }

    private void setupListeners() {
        // Botón mes anterior
        btnMesAnterior.setOnClickListener(v -> cambiarMes(-1));

        // Botón mes siguiente
        btnMesSiguiente.setOnClickListener(v -> cambiarMes(1));
    }

    private void cambiarMes(int incremento) {
        // Actualizar el mes
        mesActual += incremento;

        // Manejar cambios de año
        if (mesActual > 12) {
            mesActual = 1;
            anioActual++;
        } else if (mesActual < 1) {
            mesActual = 12;
            anioActual--;
        }

        // Actualizar calendar
        currentCalendar.set(Calendar.YEAR, anioActual);
        currentCalendar.set(Calendar.MONTH, mesActual - 1); // Calendar.MONTH es 0-based

        // Recargar disponibilidad
        cargarDisponibilidad();
    }

    private void cargarDisponibilidad() {
        // Actualizar título
        SimpleDateFormat formatoMesAnio = new SimpleDateFormat("MMMM yyyy", new Locale("es", "ES"));
        currentCalendar.set(Calendar.YEAR, anioActual);
        currentCalendar.set(Calendar.MONTH, mesActual - 1);
        tvMesAnio.setText(formatoMesAnio.format(currentCalendar.getTime()));

        // Llamar a la API
        apiService.obtenerDisponibilidadMes(idSalon, mesActual, anioActual)
                .enqueue(new Callback<List<Disponibilidad>>() {
                    @Override
                    public void onResponse(Call<List<Disponibilidad>> call, Response<List<Disponibilidad>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            List<Disponibilidad> disponibilidades = response.body();

                            // Limpiar mapa anterior
                            disponibilidadPorDia.clear();

                            // Llenar mapa con disponibilidad
                            for (Disponibilidad disp : disponibilidades) {
                                disponibilidadPorDia.put(disp.getDia(), disp.getEstado());
                            }

                            // Generar calendario
                            generarCalendario();
                        } else {
                            Toast.makeText(CalendarBookingActivity.this,
                                    "Error al cargar disponibilidad",
                                    Toast.LENGTH_SHORT).show();
                            Log.e(TAG, "Error response: " + response.code());
                        }
                    }

                    @Override
                    public void onFailure(Call<List<Disponibilidad>> call, Throwable t) {
                        Toast.makeText(CalendarBookingActivity.this,
                                "Error de conexión: " + t.getMessage(),
                                Toast.LENGTH_SHORT).show();
                        Log.e(TAG, "Error de red: " + t.getMessage());
                    }
                });
    }

    private void generarCalendario() {
        // Limpiar grid
        calendarGrid.removeAllViews();

        // Configurar grid: 7 columnas (días de la semana)
        calendarGrid.setColumnCount(7);

        // ✅ CORRECCIÓN: Clonar calendario para no modificar el original
        Calendar cal = (Calendar) currentCalendar.clone();
        cal.set(Calendar.DAY_OF_MONTH, 1);

        int primerDiaSemana = cal.get(Calendar.DAY_OF_WEEK); // 1=Domingo, 2=Lunes, etc.
        int diasEnMes = cal.getActualMaximum(Calendar.DAY_OF_MONTH);

        // ✅ CORRECCIÓN: Calcular espacios vacíos correctamente
        // Layout tiene: Dom(0), Lun(1), Mar(2), Mié(3), Jue(4), Vie(5), Sáb(6)
        // Calendar.DAY_OF_WEEK: 1=Dom, 2=Lun, 3=Mar, 4=Mié, 5=Jue, 6=Vie, 7=Sáb
        int espaciosVacios = primerDiaSemana - 1; // Domingo=0 espacios, Lunes=1, etc.

        // Logs para debugging
        Log.d(TAG, "=== Generando Calendario ===");
        Log.d(TAG, "Mes: " + mesActual + "/" + anioActual);
        Log.d(TAG, "Primer día de la semana: " + primerDiaSemana + " (1=Dom, 2=Lun, ..., 7=Sáb)");
        Log.d(TAG, "Espacios vacíos: " + espaciosVacios);
        Log.d(TAG, "Días en el mes: " + diasEnMes);

        // Agregar espacios vacíos antes del primer día
        for (int i = 0; i < espaciosVacios; i++) {
            View espacioVacio = new View(this);
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = 0;
            params.height = getResources().getDimensionPixelSize(R.dimen.calendar_day_height);
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            espacioVacio.setLayoutParams(params);
            calendarGrid.addView(espacioVacio);
        }

        // Agregar días del mes
        for (int dia = 1; dia <= diasEnMes; dia++) {
            CardView diaCard = crearDiaView(dia);
            calendarGrid.addView(diaCard);
        }
    }

    private CardView crearDiaView(final int dia) {
        CardView cardView = new CardView(this);

        // Configurar tamaño y márgenes
        GridLayout.LayoutParams params = new GridLayout.LayoutParams();
        params.width = 0;
        params.height = getResources().getDimensionPixelSize(R.dimen.calendar_day_height);
        params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
        params.setMargins(4, 4, 4, 4);
        cardView.setLayoutParams(params);
        cardView.setRadius(8f);
        cardView.setCardElevation(2f);

        // Crear TextView para el número del día
        TextView tvDia = new TextView(this);
        tvDia.setText(String.valueOf(dia));
        tvDia.setTextSize(16);
        tvDia.setTextColor(getResources().getColor(android.R.color.white, null));
        tvDia.setGravity(android.view.Gravity.CENTER);

        // Establecer color según disponibilidad
        String estado = disponibilidadPorDia.get(dia);
        if ("ocupado".equals(estado)) {
            cardView.setCardBackgroundColor(getResources().getColor(R.color.red_occupied, null)); // Rojo/Rosa
        } else {
            cardView.setCardBackgroundColor(getResources().getColor(R.color.green_available, null)); // Verde
        }

        // Agregar TextView al CardView
        cardView.addView(tvDia);

        // Click listener
        final String estadoFinal = estado;
        cardView.setOnClickListener(v -> {
            if ("disponible".equals(estadoFinal) || estadoFinal == null) {
                // Crear fecha completa en formato YYYY-MM-DD
                String fechaSeleccionada = String.format(Locale.US, "%d-%02d-%02d", anioActual, mesActual, dia);

                Log.d(TAG, "Fecha seleccionada: " + fechaSeleccionada);

                // Ir a BookingFormActivity con la fecha seleccionada
                Intent intent = new Intent(CalendarBookingActivity.this, BookingFormActivity.class);
                intent.putExtra("id_salon", idSalon);
                intent.putExtra("nombre_salon", nombreSalon);
                intent.putExtra("fecha_seleccionada", fechaSeleccionada);
                startActivity(intent);
            } else {
                Toast.makeText(CalendarBookingActivity.this,
                        "Este día ya está ocupado",
                        Toast.LENGTH_SHORT).show();
            }
        });

        return cardView;
    }
}

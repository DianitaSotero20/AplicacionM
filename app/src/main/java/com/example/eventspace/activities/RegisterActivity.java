package com.example.eventspace.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.eventspace.R;
import com.example.eventspace.api.ApiClient;
import com.example.eventspace.api.ApiService;
import com.example.eventspace.dto.TokenResponse;
import com.example.eventspace.dto.UsuarioRegistro;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {

    private EditText etNombre, etEmail, etPassword, etTelefono;
    private AutoCompleteTextView etTipoUsuario; // ✅ NUEVO
    private Button btnRegister;
    private TextView tvLogin;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        initializeViews();
        setupDropdown(); // ✅ NUEVO
        setupListeners();
    }

    private void initializeViews() {
        etNombre = findViewById(R.id.etNombre);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etTelefono = findViewById(R.id.etTelefono);
        etTipoUsuario = findViewById(R.id.etTipoUsuario); // ✅ NUEVO
        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvLogin);
        apiService = ApiClient.getClient().create(ApiService.class);
    }

    // ✅ NUEVO: Configurar dropdown de tipo de usuario
    private void setupDropdown() {
        String[] tiposUsuario = new String[]{"cliente", "dueño"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                tiposUsuario
        );
        etTipoUsuario.setAdapter(adapter);

        // Establecer valor por defecto
        etTipoUsuario.setText("cliente", false);
    }

    private void setupListeners() {
        btnRegister.setOnClickListener(v -> validarYRegistrar());
        tvLogin.setOnClickListener(v -> finish());
    }

    private void validarYRegistrar() {
        String nombre = etNombre.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();
        String tipoUsuario = etTipoUsuario.getText().toString().trim(); // ✅ NUEVO

        // Validación de campos vacíos
        if (nombre.isEmpty() || email.isEmpty() || password.isEmpty() ||
                telefono.isEmpty() || tipoUsuario.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validación de longitud de contraseña
        if (password.length() < 6) {
            Toast.makeText(this, "La contraseña debe tener al menos 6 caracteres", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validación de email
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Ingresa un email válido", Toast.LENGTH_SHORT).show();
            return;
        }

        // ✅ Validación de tipo de usuario
        if (!tipoUsuario.equals("cliente") && !tipoUsuario.equals("organizador")) {
            Toast.makeText(this, "Selecciona un tipo de usuario válido", Toast.LENGTH_SHORT).show();
            return;
        }

        realizarRegistro(nombre, email, password, telefono, tipoUsuario); // ✅ ACTUALIZADO
    }

    private void realizarRegistro(String nombre, String email, String password,
                                  String telefono, String tipoUsuario) { // ✅ ACTUALIZADO
        UsuarioRegistro registro = new UsuarioRegistro(nombre, email, password,
                telefono, tipoUsuario); // ✅ ACTUALIZADO

        apiService.registrarUsuario(registro).enqueue(new Callback<TokenResponse>() {
            @Override
            public void onResponse(Call<TokenResponse> call, Response<TokenResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Toast.makeText(RegisterActivity.this,
                            "Registro exitoso. Ahora puedes iniciar sesión",
                            Toast.LENGTH_LONG).show();

                    finish();

                } else {
                    String errorMsg = "Error en el registro";
                    try {
                        if (response.errorBody() != null) {
                            errorMsg = response.errorBody().string();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    Toast.makeText(RegisterActivity.this,
                            errorMsg,
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<TokenResponse> call, Throwable t) {
                Toast.makeText(RegisterActivity.this,
                        "Error de conexión: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
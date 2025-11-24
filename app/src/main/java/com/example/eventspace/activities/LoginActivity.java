package com.example.eventspace.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.eventspace.R;
import com.example.eventspace.api.ApiClient;
import com.example.eventspace.api.ApiService;
import com.example.eventspace.dto.TokenResponse;
import com.example.eventspace.dto.UsuarioLogin;
import com.example.eventspace.utils.SharedPreferencesUtil;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvRegister;
    private SharedPreferencesUtil preferencesUtil;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        preferencesUtil = new SharedPreferencesUtil(this);

        // Si el usuario ya está autenticado, ir a MainActivity
        if (preferencesUtil.estoyAutenticado()) {
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
            finish();
        }

        initializeViews();
        setupListeners();
    }

    private void initializeViews() {
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);
        apiService = ApiClient.getClient().create(ApiService.class);
    }

    private void setupListeners() {
        btnLogin.setOnClickListener(v -> validarYLogin());
        tvRegister.setOnClickListener(v -> startActivity(new Intent(LoginActivity.this, RegisterActivity.class)));
    }

    private void validarYLogin() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        realizarLogin(email, password);
    }

    private void realizarLogin(String email, String password) {
        UsuarioLogin login = new UsuarioLogin(email, password);

        apiService.loginUsuario(login).enqueue(new Callback<TokenResponse>() {
            @Override
            public void onResponse(Call<TokenResponse> call, Response<TokenResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    TokenResponse tokenResponse = response.body();

                    preferencesUtil.guardarToken(tokenResponse.getAccessToken());
                    preferencesUtil.guardarUsuario(tokenResponse.getIdUsuario(), tokenResponse.getNombre());

                    Toast.makeText(LoginActivity.this, "¡Bienvenido " + tokenResponse.getNombre() + "!", Toast.LENGTH_SHORT).show();

                    startActivity(new Intent(LoginActivity.this, MainActivity.class));
                    finish();
                } else {
                    Toast.makeText(LoginActivity.this, "Credenciales inválidas", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<TokenResponse> call, Throwable t) {
                Toast.makeText(LoginActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}


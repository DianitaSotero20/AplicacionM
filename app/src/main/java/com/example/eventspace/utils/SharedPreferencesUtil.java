package com.example.eventspace.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SharedPreferencesUtil {
    private static final String PREF_NAME = "EventSpace";
    private static final String TOKEN_KEY = "access_token";
    private static final String USER_ID_KEY = "id_usuario";
    private static final String USER_NAME_KEY = "nombre";

    private SharedPreferences preferences;

    public SharedPreferencesUtil(Context context) {
        preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void guardarToken(String token) {
        preferences.edit().putString(TOKEN_KEY, token).apply();
    }

    public String obtenerToken() {
        return preferences.getString(TOKEN_KEY, null);
    }

    public void guardarUsuario(int idUsuario, String nombre) {
        preferences.edit()
                .putInt(USER_ID_KEY, idUsuario)
                .putString(USER_NAME_KEY, nombre)
                .apply();
    }

    public int obtenerIdUsuario() {
        return preferences.getInt(USER_ID_KEY, -1);
    }

    public String obtenerNombreUsuario() {
        return preferences.getString(USER_NAME_KEY, null);
    }

    public boolean estoyAutenticado() {
        return obtenerToken() != null;
    }

    public void limpiar() {
        preferences.edit().clear().apply();
    }
}


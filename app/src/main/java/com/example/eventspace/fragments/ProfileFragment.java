package com.example.eventspace.fragments;


import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.example.eventspace.R;
import com.example.eventspace.activities.LoginActivity;
import com.example.eventspace.utils.SharedPreferencesUtil;

public class ProfileFragment extends Fragment {

    private TextView tvNombreUsuario, tvCorreoUsuario;
    private Button btnCerrarSesion;
    private SharedPreferencesUtil preferencesUtil;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        preferencesUtil = new SharedPreferencesUtil(getContext());

        tvNombreUsuario = view.findViewById(R.id.tvNombreUsuario);
        tvCorreoUsuario = view.findViewById(R.id.tvCorreoUsuario);
        btnCerrarSesion = view.findViewById(R.id.btnCerrarSesion);

        String nombreUsuario = preferencesUtil.obtenerNombreUsuario();
        tvNombreUsuario.setText(nombreUsuario != null ? nombreUsuario : "Usuario");

        btnCerrarSesion.setOnClickListener(v -> {
            preferencesUtil.limpiar();
            Intent intent = new Intent(getContext(), LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            getActivity().finish();
        });
    }
}


package com.example.eventspace.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.eventspace.R;
import com.example.eventspace.models.Salon;

import java.util.List;

public class SalonAdapter extends RecyclerView.Adapter<SalonAdapter.SalonViewHolder> {

    private List<Salon> salones;
    private OnSalonClickListener listener;

    public interface OnSalonClickListener {
        void onSalonClick(Salon salon);
    }

    public SalonAdapter(List<Salon> salones, OnSalonClickListener listener) {
        this.salones = salones;
        this.listener = listener;
    }

    @Override
    public SalonViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_salon, parent, false);
        return new SalonViewHolder(view);
    }

    @Override
    public void onBindViewHolder(SalonViewHolder holder, int position) {
        Salon salon = salones.get(position);

        holder.tvNombreSalon.setText(salon.getNombre());
        holder.tvCapacidad.setText(
                String.format("Capacidad: %d personas", salon.getCapacidadMaxima())
        );

        String ubicacion = salon.getColonia() + ", " + salon.getCiudad();
        holder.tvUbicacion.setText(ubicacion);

        holder.tvPrecio.setText(String.format("$%,.0f", salon.getPrecioBasico()));

        // 🔹 CARGAR IMAGEN DEL SALÓN
        String urlImagen = salon.getImagenUrl();  // viene tal cual de la API

        if (urlImagen != null && !urlImagen.isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(urlImagen) // ya es "http://192.168.1.40:8000/uploads/salones/salon1.png"
                    .placeholder(R.drawable.ic_image_placeholder) // pon un drawable tuyo
                    .error(R.drawable.ic_image_placeholder)
                    .into(holder.ivSalon);
        } else {
            holder.ivSalon.setImageResource(R.drawable.ic_image_placeholder);
        }

        holder.itemView.setOnClickListener(v -> listener.onSalonClick(salon));
    }

    @Override
    public int getItemCount() {
        return salones.size();
    }

    static class SalonViewHolder extends RecyclerView.ViewHolder {
        ImageView ivSalon;
        TextView tvNombreSalon, tvCapacidad, tvUbicacion, tvPrecio;

        SalonViewHolder(View itemView) {
            super(itemView);
            ivSalon = itemView.findViewById(R.id.ivSalon);
            tvNombreSalon = itemView.findViewById(R.id.tvNombreSalon);
            tvCapacidad = itemView.findViewById(R.id.tvCapacidad);
            tvUbicacion = itemView.findViewById(R.id.tvUbicacion);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
        }
    }
}

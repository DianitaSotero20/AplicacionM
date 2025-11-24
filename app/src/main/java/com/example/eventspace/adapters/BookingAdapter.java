package com.example.eventspace.adapters;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.eventspace.R;
import com.example.eventspace.dto.Solicitud;
import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    private List<Solicitud> solicitudes;
    private OnBookingActionListener listener;

    public interface OnBookingActionListener {
        void onVerDetalles(Solicitud solicitud);
        void onCancelar(int idSolicitud);
    }

    public BookingAdapter(List<Solicitud> solicitudes, OnBookingActionListener listener) {
        this.solicitudes = solicitudes;
        this.listener = listener;
    }

    @Override
    public BookingViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_booking, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(BookingViewHolder holder, int position) {
        Solicitud solicitud = solicitudes.get(position);

        // 🔹 1) Obtener la URL que viene del API
        String imageUrl = solicitud.getImagenUrl();

        // 🔹 2) Si no empieza con http, le agregamos el host de la API
        if (imageUrl != null && !imageUrl.isEmpty()) {
            if (!imageUrl.startsWith("http")) {
                // si viene "uploads/salones/salon1.png" o "/uploads/salones/salon1.png"
                if (imageUrl.startsWith("/")) {
                    imageUrl = "http://192.168.1.40:8000" + imageUrl;
                } else {
                    imageUrl = "http://192.168.1.40:8000/" + imageUrl;
                }
            }

            Glide.with(holder.itemView.getContext())
                    .load(imageUrl)
                    .placeholder(R.drawable.ic_image_placeholder) // usa cualquier drawable que tengas
                    .error(R.drawable.ic_image_placeholder)
                    .into(holder.ivSalon);
        } else {
            holder.ivSalon.setImageResource(R.drawable.ic_image_placeholder);
        }

        holder.tvNombreSalon.setText(solicitud.getSalonNombre());
        holder.tvFecha.setText(solicitud.getFechaEvento());
        holder.tvPrecio.setText(String.format("$%,.0f", solicitud.getPrecioTotal()));

        // Colores según el estado
        int colorEstado;
        switch (solicitud.getEstado()) {
            case "confirmada":
                colorEstado = holder.itemView.getContext().getColor(R.color.green_confirmed);
                break;
            case "pendiente":
                colorEstado = holder.itemView.getContext().getColor(R.color.yellow_pending);
                break;
            case "cancelada":
                colorEstado = holder.itemView.getContext().getColor(R.color.red_cancelled);
                break;
            default:
                colorEstado = holder.itemView.getContext().getColor(R.color.gray);
        }
        holder.tvEstado.setText(solicitud.getEstado().toUpperCase());
        holder.tvEstado.setTextColor(colorEstado);

        holder.btnVerDetalles.setOnClickListener(v -> listener.onVerDetalles(solicitud));
        holder.btnCancelar.setOnClickListener(v -> listener.onCancelar(solicitud.getIdSolicitud()));
    }

    @Override
    public int getItemCount() {
        return solicitudes.size();
    }

    static class BookingViewHolder extends RecyclerView.ViewHolder {
        ImageView ivSalon;
        TextView tvNombreSalon, tvFecha, tvPrecio, tvEstado;
        Button btnVerDetalles, btnCancelar;

        BookingViewHolder(View itemView) {
            super(itemView);
            ivSalon = itemView.findViewById(R.id.ivSalon);
            tvNombreSalon = itemView.findViewById(R.id.tvNombreSalon);
            tvFecha = itemView.findViewById(R.id.tvFecha);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
            tvEstado = itemView.findViewById(R.id.tvEstado);
            btnVerDetalles = itemView.findViewById(R.id.btnVerDetalles);
            btnCancelar = itemView.findViewById(R.id.btnCancelar);
        }
    }
}


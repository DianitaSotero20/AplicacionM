package com.example.eventspace.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.eventspace.R;
import com.example.eventspace.dto.ServicioAdicional;
import java.util.List;

public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ServiceViewHolder> {

    private List<ServicioAdicional> servicios;
    private OnServiceSelectedListener listener;

    public interface OnServiceSelectedListener {
        void onServiceSelected(ServicioAdicional servicio);
    }

    public ServiceAdapter(List<ServicioAdicional> servicios, OnServiceSelectedListener listener) {
        this.servicios = servicios;
        this.listener = listener;
    }

    @Override
    public ServiceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_service, parent, false);
        return new ServiceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ServiceViewHolder holder, int position) {
        ServicioAdicional servicio = servicios.get(position);

        holder.tvNombreServicio.setText(servicio.getNombreServicio());
        holder.tvPrecioServicio.setText(String.format("$%,.0f", servicio.getPrecio()));

        holder.cbServicio.setOnCheckedChangeListener((buttonView, isChecked) -> {
            listener.onServiceSelected(servicio);
        });
    }

    @Override
    public int getItemCount() {
        return servicios.size();
    }

    static class ServiceViewHolder extends RecyclerView.ViewHolder {
        CheckBox cbServicio;
        TextView tvNombreServicio, tvPrecioServicio;

        ServiceViewHolder(View itemView) {
            super(itemView);
            cbServicio = itemView.findViewById(R.id.cbServicio);
            tvNombreServicio = itemView.findViewById(R.id.tvNombreServicio);
            tvPrecioServicio = itemView.findViewById(R.id.tvPrecioServicio);
        }
    }
}


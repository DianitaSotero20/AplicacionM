package com.example.eventspace.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.eventspace.R;
import com.example.eventspace.dto.Paquete;
import java.util.List;

public class PackageAdapter extends RecyclerView.Adapter<PackageAdapter.PackageViewHolder> {

    private List<Paquete> paquetes;

    public PackageAdapter(List<Paquete> paquetes) {
        this.paquetes = paquetes;
    }

    @Override
    public PackageViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_package, parent, false);
        return new PackageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(PackageViewHolder holder, int position) {
        Paquete paquete = paquetes.get(position);

        holder.tvNombrePaquete.setText(paquete.getNombrePaquete().toUpperCase());
        holder.tvPrecio.setText(String.format("$%,.0f", paquete.getPrecio()));
    }

    @Override
    public int getItemCount() {
        return paquetes.size();
    }

    static class PackageViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombrePaquete, tvPrecio;

        PackageViewHolder(View itemView) {
            super(itemView);
            tvNombrePaquete = itemView.findViewById(R.id.tvNombrePaquete);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
        }
    }
}


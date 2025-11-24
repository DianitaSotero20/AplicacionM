package com.example.eventspace.adapters;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.example.eventspace.R;
import com.example.eventspace.dto.Disponibilidad;
import java.util.List;

public class CalendarAdapter extends BaseAdapter {

    private Context context;
    private List<Disponibilidad> disponibilidades;
    private OnDateSelectedListener listener;
    private int selectedPosition = -1;

    public interface OnDateSelectedListener {
        void onDateSelected(String fecha);
    }

    public CalendarAdapter(Context context, List<Disponibilidad> disponibilidades, OnDateSelectedListener listener) {
        this.context = context;
        this.disponibilidades = disponibilidades;
        this.listener = listener;
    }

    @Override
    public int getCount() {
        return disponibilidades.size();
    }

    @Override
    public Object getItem(int position) {
        return disponibilidades.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_calendar_day, parent, false);
        }

        Disponibilidad disponibilidad = disponibilidades.get(position);
        TextView tvDia = convertView.findViewById(R.id.tvDia);

        tvDia.setText(String.valueOf(disponibilidad.getDia()));

        // Colores según disponibilidad
        int backgroundColor;
        if (disponibilidad.getEstado().equals("disponible")) {
            backgroundColor = context.getColor(R.color.green_available);
        } else {
            backgroundColor = context.getColor(R.color.red_occupied);
        }

        tvDia.setBackgroundColor(backgroundColor);

        // Si está seleccionado, marcar con borde
        if (selectedPosition == position) {
            tvDia.setBackgroundResource(R.drawable.bg_calendar_selected);
        }

        // Click listener
        convertView.setOnClickListener(v -> {
            if (disponibilidad.getEstado().equals("disponible")) {
                selectedPosition = position;
                listener.onDateSelected(disponibilidad.getFecha());
                notifyDataSetChanged();
            }
        });

        return convertView;
    }
}


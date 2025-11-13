package com.example.ac_investigacion_retrofit_13_11_25;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ClimaAdapter extends RecyclerView.Adapter<ClimaAdapter.ViewHolder> {

    ArrayList<Clima> lista;
    OnItemClick listener;

    public interface OnItemClick {
        void onClick(Clima clima);
    }

    public ClimaAdapter(ArrayList<Clima> lista, OnItemClick listener) {
        this.lista = lista;
        this.listener = listener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Clima c = lista.get(position);

        holder.txt1.setText(c.getCiudad());
        holder.txt2.setText(c.getTemperature());

        holder.itemView.setOnClickListener(v -> listener.onClick(c));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txt1, txt2;

        public ViewHolder(View itemView) {
            super(itemView);
            txt1 = itemView.findViewById(android.R.id.text1);
            txt2 = itemView.findViewById(android.R.id.text2);
        }
    }
}

package com.thiago.previsaodotempo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.thiago.previsaodotempo.models.WeatherResponse;

import java.util.List;

public class PrevisaoAdapter extends RecyclerView.Adapter<PrevisaoAdapter.ViewHolder> {

    private final List<WeatherResponse.Forecast> previsoes;

    public PrevisaoAdapter(List<WeatherResponse.Forecast> previsoes) {
        this.previsoes = previsoes;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_previsao, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        WeatherResponse.Forecast item = previsoes.get(position);

        holder.txtData.setText(item.date);
        holder.txtDiaSemana.setText(item.weekday);
        holder.txtDescricao.setText(item.description);
        holder.txtTemperatura.setText(item.min + "°C - " + item.max + "°C");
    }

    @Override
    public int getItemCount() {
        return previsoes != null ? previsoes.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtData, txtDiaSemana, txtDescricao, txtTemperatura;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtData = itemView.findViewById(R.id.txtData);
            txtDiaSemana = itemView.findViewById(R.id.txtDiaSemana);
            txtDescricao = itemView.findViewById(R.id.txtDescricao);
            txtTemperatura = itemView.findViewById(R.id.txtTemperatura);
        }
    }
}

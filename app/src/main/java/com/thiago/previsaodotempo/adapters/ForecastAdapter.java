package com.thiago.previsaodotempo.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.thiago.previsaodotempo.R;
import com.thiago.previsaodotempo.models.WeatherResponse;
import java.util.List;

public class ForecastAdapter extends RecyclerView.Adapter<ForecastAdapter.ViewHolder> {

    private List<WeatherResponse.Forecast> forecastList;

    public ForecastAdapter(List<WeatherResponse.Forecast> list) {
        this.forecastList = list;
    }

    @NonNull
    @Override
    public ForecastAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_forecast, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ForecastAdapter.ViewHolder holder, int position) {
        WeatherResponse.Forecast f = forecastList.get(position);
        holder.txtDate.setText(f.weekday + " - " + f.date);
        holder.txtDesc.setText(f.description);
        holder.txtTemp.setText("Máx: " + f.max + "°  Mín: " + f.min + "°");
    }

    @Override
    public int getItemCount() {
        return forecastList != null ? forecastList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtDate, txtDesc, txtTemp;
        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtDate = itemView.findViewById(R.id.txtDate);
            txtDesc = itemView.findViewById(R.id.txtDesc);
            txtTemp = itemView.findViewById(R.id.txtTemp);
        }
    }
}

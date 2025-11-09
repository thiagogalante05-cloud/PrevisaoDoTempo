package com.thiago.previsaodotempo;


import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.thiago.previsaodotempo.models.WeatherResponse;
import com.thiago.previsaodotempo.network.ApiClient;
import com.thiago.previsaodotempo.network.WeatherService;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PrevisaoFragment extends Fragment {

    private RecyclerView recyclerView;
    private PrevisaoAdapter adapter;
    private List<WeatherResponse.Forecast> listaPrevisao;

    private static final String API_KEY = "5f72b1cc"; // coloque aqui sua chave do HG Brasil
    private static final String DEFAULT_CITY = "Londrina,PR"; // cidade padrão

    public PrevisaoFragment() {
        // Construtor vazio
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_previsao, container, false);

        recyclerView = view.findViewById(R.id.recyclerPrevisao);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        listaPrevisao = new ArrayList<>();
        adapter = new PrevisaoAdapter(listaPrevisao);
        recyclerView.setAdapter(adapter);

        carregarPrevisao(DEFAULT_CITY);

        return view;
    }

    private void carregarPrevisao(String cidade) {
        WeatherService service = ApiClient.getClient().create(WeatherService.class);
        Call<WeatherResponse> call = service.getWeather(API_KEY, cidade);

        call.enqueue(new Callback<WeatherResponse>() {
            @Override
            public void onResponse(@NonNull Call<WeatherResponse> call,
                                   @NonNull Response<WeatherResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    WeatherResponse.Results results = response.body().results;

                    if (results != null && results.forecast != null) {
                        listaPrevisao.clear();
                        listaPrevisao.addAll(results.forecast);
                        adapter.notifyDataSetChanged();
                    }
                } else {
                    Toast.makeText(getContext(), "Erro ao obter dados", Toast.LENGTH_SHORT).show();
                    Log.e("API_ERROR", "Erro na resposta: " + response.code());
                }
            }

            @Override
            public void onFailure(@NonNull Call<WeatherResponse> call, @NonNull Throwable t) {
                Toast.makeText(getContext(), "Falha: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e("API_ERROR", "Falha: ", t);
            }
        });
    }
}

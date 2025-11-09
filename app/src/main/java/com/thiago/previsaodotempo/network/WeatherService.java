package com.thiago.previsaodotempo.network;

import com.thiago.previsaodotempo.models.WeatherResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface WeatherService {

    // Chama a API de previsão do tempo do HG Brasil
    @GET("weather")
    Call<WeatherResponse> getWeather(
            @Query("key") String apiKey,
            @Query("city_name") String cityName
    );
}

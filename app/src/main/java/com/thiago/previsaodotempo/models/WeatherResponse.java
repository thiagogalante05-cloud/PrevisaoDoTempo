package com.thiago.previsaodotempo.models;


import java.util.List;

public class WeatherResponse {
    public Results results;

    public static class Results {
        public String city;
        public String temp;
        public List<Forecast> forecast;
    }

    public static class Forecast {
        public String date;
        public String weekday;
        public int max;
        public int min;
        public String description;
        public String condition; // condition slug (ex: clear_day)
    }
}

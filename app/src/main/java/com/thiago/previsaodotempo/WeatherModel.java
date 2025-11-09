package com.thiago.previsaodotempo;

public class WeatherModel {
    private String cidade;
    private String temperatura;
    private String condicao; // nome consistente com PrevisaoFragment

    public WeatherModel(String cidade, String temperatura, String condicao) {
        this.cidade = cidade;
        this.temperatura = temperatura;
        this.condicao = condicao;
    }

    public String getCidade() {
        return cidade;
    }

    public String getTemperatura() {
        return temperatura;
    }

    public String getCondicao() {
        return condicao;
    }
}

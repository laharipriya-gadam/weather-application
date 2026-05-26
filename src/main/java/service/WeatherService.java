package com.example.weather.service;

import com.example.weather.model.WeatherResponse;
import org.json.JSONObject;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    private final String API_KEY = "f26efcc1f3cce28f8bbde91e5821f7df";

    public WeatherResponse getWeather(String city) {

        String url =
                "https://api.openweathermap.org/data/2.5/weather?q="
                        + city
                        + "&appid="
                        + API_KEY
                        + "&units=metric";

        RestTemplate restTemplate = new RestTemplate();

        String result = restTemplate.getForObject(url, String.class);

        JSONObject json = new JSONObject(result);

        String country =
                json.getJSONObject("sys")
                        .getString("country");

        double temp =
                json.getJSONObject("main")
                        .getDouble("temp");

        int humidity =
                json.getJSONObject("main")
                        .getInt("humidity");

        double wind =
                json.getJSONObject("wind")
                        .getDouble("speed");

        String condition =
                json.getJSONArray("weather")
                        .getJSONObject(0)
                        .getString("main");

        return new WeatherResponse(
                city,
                country,
                temp + "°C",
                condition,
                humidity + "%",
                wind + " km/h"
        );
    }
}
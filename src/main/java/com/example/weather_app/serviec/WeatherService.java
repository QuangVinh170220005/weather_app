package com.example.weather_app.serviec;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {
    @Value("${openWeather.api.key}")
    private String apikey;

    @Value("${openWeather.base.url}")
    private String baseURL;

    private final RestTemplate restTem = new RestTemplate();

    public JsonNode getWeather(String city){
        String url = baseURL + "?q=" + city + "&appid=" + apikey + "&units=metric&lang=vi";
        return restTem.getForObject(url, JsonNode.class);
    }
}

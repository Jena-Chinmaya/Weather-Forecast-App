package com.weather.service;
import com.weather.dto.WeatherDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.weather.model.WeatherResponse;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public WeatherResponse getCurrentWeather(String city) {

        String url = apiUrl + "/weather?q=" + city
                   + "&appid=" + apiKey
                   + "&units=metric";

        return restTemplate.getForObject(url, WeatherResponse.class);
    }
    public WeatherDTO getCurrentWeatherDTO(String city) {

        WeatherResponse response = getCurrentWeather(city);

        return new WeatherDTO(
                response.getName(),
                response.getMain().getTemp(),
                response.getMain().getHumidity(),
                response.getWeather()[0].getDescription()
        );
    }
}
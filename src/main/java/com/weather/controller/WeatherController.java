package com.weather.controller;
import com.weather.dto.WeatherDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.weather.model.WeatherResponse;
import com.weather.service.WeatherService;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    @GetMapping("/{city}")
    public WeatherResponse getWeather(@PathVariable String city) {
        return weatherService.getCurrentWeather(city);
    }
    
    @GetMapping("/clean/{city}")
    public WeatherDTO getCleanWeather(@PathVariable String city) {
        return weatherService.getCurrentWeatherDTO(city);
    }
}
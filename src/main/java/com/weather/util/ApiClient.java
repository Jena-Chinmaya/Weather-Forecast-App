package com.weather.util;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ApiClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public String getDataFromApi(String url) {
        return restTemplate.getForObject(url, String.class);
    }
}

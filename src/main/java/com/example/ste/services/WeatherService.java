package com.example.ste.services;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WeatherService {

    private final RestClient restClient = RestClient.create();

    public String getForecast() {
        return restClient.get()
            .uri("https://api-open.data.gov.sg/v2/real-time/api/two-hr-forecast")
            .retrieve()
            .body(String.class);
    }
}
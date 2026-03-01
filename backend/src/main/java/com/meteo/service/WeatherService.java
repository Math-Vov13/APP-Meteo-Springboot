package com.meteo.service;

import com.meteo.dto.WeatherDTO;
import com.meteo.mapper.WeatherMapper;
import com.meteo.model.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class WeatherService {

    private final WebClient webClient;
    private final WeatherMapper weatherMapper;

    @Value("${openweather.api.key}")
    private String apiKey;

    public WeatherService(WebClient webClient, WeatherMapper weatherMapper) {
        this.webClient = webClient;
        this.weatherMapper = weatherMapper;
    }

    public Mono<WeatherDTO> getCurrentWeather(String city) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/weather")
                        .queryParam("q", city)
                        .queryParam("appid", apiKey)
                        .queryParam("units", "metric")
                        .queryParam("lang", "fr")
                        .build())
                .retrieve()
                .bodyToMono(WeatherResponse.class)
                .map(weatherMapper::toDTO);
    }

    public Mono<WeatherDTO> getWeatherByCoordinates(double lat, double lon) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/weather")
                        .queryParam("lat", lat)
                        .queryParam("lon", lon)
                        .queryParam("appid", apiKey)
                        .queryParam("units", "metric")
                        .queryParam("lang", "fr")
                        .build())
                .retrieve()
                .bodyToMono(WeatherResponse.class)
                .map(weatherMapper::toDTO);
    }
}

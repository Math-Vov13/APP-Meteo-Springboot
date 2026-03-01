package com.meteo.controller;

import com.meteo.dto.WeatherDTO;
import com.meteo.service.WeatherService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/weather")
@CrossOrigin(origins = "http://localhost:4200")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/city/{city}")
    public Mono<WeatherDTO> getWeatherByCity(@PathVariable String city) {
        return weatherService.getCurrentWeather(city);
    }

    @GetMapping("/coordinates")
    public Mono<WeatherDTO> getWeatherByCoordinates(
            @RequestParam double lat,
            @RequestParam double lon) {
        return weatherService.getWeatherByCoordinates(lat, lon);
    }
}

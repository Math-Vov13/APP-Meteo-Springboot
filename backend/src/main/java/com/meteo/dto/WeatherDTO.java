package com.meteo.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WeatherDTO {
    private String city;
    private String country;
    private Double temperature;
    private Double feelsLike;
    private String description;
    private Integer humidity;
    private Double windSpeed;
    private String icon;
}

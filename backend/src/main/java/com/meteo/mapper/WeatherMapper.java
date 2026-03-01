package com.meteo.mapper;

import com.meteo.dto.WeatherDTO;
import com.meteo.model.WeatherResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface WeatherMapper {

    @Mapping(source = "name", target = "city")
    @Mapping(source = "sys.country", target = "country")
    @Mapping(source = "main.temp", target = "temperature")
    @Mapping(source = "main.feelsLike", target = "feelsLike")
    @Mapping(source = "weather", target = "description", qualifiedByName = "getDescription")
    @Mapping(source = "main.humidity", target = "humidity")
    @Mapping(source = "wind.speed", target = "windSpeed")
    @Mapping(source = "weather", target = "icon", qualifiedByName = "getIcon")
    WeatherDTO toDTO(WeatherResponse response);

    @Named("getDescription")
    default String getDescription(java.util.List<WeatherResponse.Weather> weatherList) {
        return weatherList != null && !weatherList.isEmpty() 
            ? weatherList.get(0).getDescription() 
            : null;
    }

    @Named("getIcon")
    default String getIcon(java.util.List<WeatherResponse.Weather> weatherList) {
        return weatherList != null && !weatherList.isEmpty() 
            ? weatherList.get(0).getIcon() 
            : null;
    }
}

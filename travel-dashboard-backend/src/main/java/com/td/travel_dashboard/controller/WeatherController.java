package com.td.travel_dashboard.controller;

import com.td.travel_dashboard.dto.WeatherSummaryDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class WeatherController {

    @GetMapping("/api/weather/current")
    public WeatherSummaryDto getCurrentWeather(@RequestParam String city,
                                               @RequestParam(required = false) String country) {
        WeatherSummaryDto dto = new WeatherSummaryDto();
        dto.setCity(city);
        dto.setCountry(country != null ? country : "Unknown");
        dto.setDescription("Sunny");
        dto.setTemperature(12.5);
        dto.setFeelsLike(8.0);
        dto.setMinTemp(18.0);
        dto.setMaxTemp(23.0);
        dto.setHumidity(60);
        return dto;
    }

}

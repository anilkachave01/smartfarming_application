package com.example.smartfarming.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.smartfarming.model.Weather;
import com.example.smartfarming.service.WeatherService;

@RestController
@RequestMapping("/api/weather")
@CrossOrigin(origins = "*") // React frontend access साठी
public class WeatherController {

    private final WeatherService service;

    public WeatherController(WeatherService service) {
        this.service = service;
    }

    @GetMapping
    public List<Weather> getAllWeather() {
        return service.getAll();
    }
}

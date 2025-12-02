package com.example.smartfarming.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.smartfarming.model.Weather;
import com.example.smartfarming.repository.WeatherRepository;

@Service
public class WeatherService {

    private final WeatherRepository repo;

    public WeatherService(WeatherRepository repo) {
        this.repo = repo;
    }

    public List<Weather> getAll() {
        return repo.findAll();
    }
}

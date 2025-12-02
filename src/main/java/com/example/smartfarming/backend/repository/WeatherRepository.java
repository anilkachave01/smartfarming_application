package com.example.smartfarming.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smartfarming.model.Weather;

public interface WeatherRepository extends JpaRepository<Weather, Long> {
    // Standard CRUD operations available from JpaRepository
}

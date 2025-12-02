package com.example.smartfarming;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.smartfarming.model.Crop;
import com.example.smartfarming.model.MarketPrice;
import com.example.smartfarming.model.Weather;
import com.example.smartfarming.repository.CropRepository;
import com.example.smartfarming.repository.MarketPriceRepository;
import com.example.smartfarming.repository.WeatherRepository;

@SpringBootApplication
public class SmartFarmingApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartFarmingApplication.class, args);
    }

    // Demo data loader
    @Bean
    CommandLineRunner seedData(CropRepository cropRepo, MarketPriceRepository marketRepo, WeatherRepository weatherRepo) {
        return args -> {
            if(cropRepo.count() == 0){
                cropRepo.save(new Crop("Wheat", "Rabi", "Loamy", "Good for cool season"));
                cropRepo.save(new Crop("Rice", "Kharif", "Clayey", "Needs waterlogged fields"));
                cropRepo.save(new Crop("Maize", "Kharif", "Loamy", "High yield crop"));
            }

            if(marketRepo.count() == 0){
                marketRepo.save(new MarketPrice("Wheat", 2500.0));
                marketRepo.save(new MarketPrice("Rice", 3000.0));
                marketRepo.save(new MarketPrice("Maize", 2200.0));
            }

            if(weatherRepo.count() == 0){
                weatherRepo.save(new Weather("Pune", "Sunny", 32));
                weatherRepo.save(new Weather("Mumbai", "Rainy", 28));
                weatherRepo.save(new Weather("Nagpur", "Cloudy", 30));
            }
        };
    }
}

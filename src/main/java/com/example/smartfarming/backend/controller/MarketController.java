package com.example.smartfarming.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.smartfarming.model.MarketPrice;
import com.example.smartfarming.service.MarketService;

@RestController
@RequestMapping("/api/market")
@CrossOrigin(origins = "*") // React frontend access साठी
public class MarketController {

    private final MarketService service;

    public MarketController(MarketService service) {
        this.service = service;
    }

    @GetMapping
    public List<MarketPrice> getAllMarketPrices() {
        return service.getAll();
    }
}

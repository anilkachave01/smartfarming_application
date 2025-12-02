package com.example.smartfarming.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.smartfarming.model.MarketPrice;
import com.example.smartfarming.repository.MarketPriceRepository;

@Service
public class MarketService {

    private final MarketPriceRepository repo;

    public MarketService(MarketPriceRepository repo) {
        this.repo = repo;
    }

    public List<MarketPrice> getAll() {
        return repo.findAll();
    }
}

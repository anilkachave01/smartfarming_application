package com.example.smartfarming.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smartfarming.model.MarketPrice;

public interface MarketPriceRepository extends JpaRepository<MarketPrice, Long> {
    // Standard CRUD operations available from JpaRepository
}

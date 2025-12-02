package com.example.smartfarming.model;

import javax.persistence.*;

@Entity
@Table(name="market_prices")
public class MarketPrice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cropName;
    private Double price;

    public MarketPrice() {}

    public MarketPrice(String cropName, Double price) {
        this.cropName = cropName;
        this.price = price;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCropName() { return cropName; }
    public void setCropName(String cropName) { this.cropName = cropName; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}

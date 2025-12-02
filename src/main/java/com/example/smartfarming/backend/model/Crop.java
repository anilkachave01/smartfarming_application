package com.example.smartfarming.model;

import javax.persistence.*;

@Entity
@Table(name="crops")
public class Crop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String season;
    private String soilType;
    private String details;

    public Crop() {}

    public Crop(String name, String season, String soilType, String details) {
        this.name = name;
        this.season = season;
        this.soilType = soilType;
        this.details = details;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSeason() { return season; }
    public void setSeason(String season) { this.season = season; }

    public String getSoilType() { return soilType; }
    public void setSoilType(String soilType) { this.soilType = soilType; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
}

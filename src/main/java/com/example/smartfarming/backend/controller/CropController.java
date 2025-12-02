package com.example.smartfarming.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.smartfarming.model.Crop;
import com.example.smartfarming.service.CropService;

@RestController
@RequestMapping("/api/crops")
@CrossOrigin(origins = "*") // React frontend access साठी
public class CropController {

    private final CropService service;

    public CropController(CropService service) {
        this.service = service;
    }

    @GetMapping
    public List<Crop> getAllCrops() {
        return service.getAll();
    }

    @GetMapping("/season/{season}")
    public List<Crop> getCropsBySeason(@PathVariable String season) {
        return service.getBySeason(season);
    }
}

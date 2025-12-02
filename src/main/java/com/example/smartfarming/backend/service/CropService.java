package com.example.smartfarming.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.smartfarming.model.Crop;
import com.example.smartfarming.repository.CropRepository;

@Service
public class CropService {
    private final CropRepository repo;
    public CropService(CropRepository repo){this.repo=repo;}
    public List<Crop> getAll(){return repo.findAll();}
    public List<Crop> getBySeason(String season){return repo.findBySeasonIgnoreCase(season);}
    public Crop save(Crop c){return repo.save(c);}
}

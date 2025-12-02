package com.example.smartfarming.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smartfarming.model.Crop;
import java.util.List;

public interface CropRepository extends JpaRepository<Crop, Long> {
    // Find crops by season (case-insensitive)
    List<Crop> findBySeasonIgnoreCase(String season);
}

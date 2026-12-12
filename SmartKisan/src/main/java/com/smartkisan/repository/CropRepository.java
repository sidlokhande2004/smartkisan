package com.smartkisan.repository;

import com.smartkisan.model.Crop;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CropRepository
        extends JpaRepository<Crop, Long> {

    List<Crop> findAllByOrderByNameAsc();

    Optional<Crop> findByNameIgnoreCase(
            String name
    );
}
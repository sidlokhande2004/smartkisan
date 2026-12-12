package com.smartkisan.service;

import com.smartkisan.model.Crop;
import com.smartkisan.repository.CropRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CropService {

    private final CropRepository cropRepository;

    public CropService(
            CropRepository cropRepository
    ) {
        this.cropRepository = cropRepository;
    }

    public List<Crop> getAllCrops() {
        return cropRepository.findAllByOrderByNameAsc();
    }
}
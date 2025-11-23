package com.harvesthub.dao;

import java.util.List;

import com.harvesthub.model.Crop;

public interface CropDAO {
    List<Crop> getAllCrops();
    Crop getCropById(int cropId);
    void addCrop(Crop crop);
    void updateCrop(Crop crop);
    void deleteCrop(int cropId);
}

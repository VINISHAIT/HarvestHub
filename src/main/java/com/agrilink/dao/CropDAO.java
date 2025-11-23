package com.agrilink.dao;

import com.agrilink.model.Crop;
import java.util.List;

public interface CropDAO {
    List<Crop> getAllCrops();
    Crop getCropById(int cropId);
    void addCrop(Crop crop);
    void updateCrop(Crop crop);
    void deleteCrop(int cropId);
}

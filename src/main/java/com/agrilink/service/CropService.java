package com.agrilink.service;

import com.agrilink.model.Crop;
import java.util.List;

public interface CropService {
    boolean addCrop(Crop crop);
    List<Crop> getAllCrops();
    //List<Crop> getCropsByFarmer(int farmerId);
	Crop getCropById(int id);
	void updateCrop(Crop crop);
	void deleteCrop(int id);
}

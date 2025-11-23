package com.harvesthub.service;

import java.util.List;

import com.harvesthub.model.Crop;

public interface CropService {
    boolean addCrop(Crop crop);
    List<Crop> getAllCrops();
    //List<Crop> getCropsByFarmer(int farmerId);
	Crop getCropById(int id);
	void updateCrop(Crop crop);
	void deleteCrop(int id);
}

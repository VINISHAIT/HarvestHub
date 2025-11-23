package com.harvesthub.service;

import com.harvesthub.dao.CropDAOImpl;
import com.harvesthub.model.Crop;

import java.util.List;

public class CropServiceImpl implements CropService{

    private CropDAOImpl cropDAO = new CropDAOImpl();

    public boolean addCrop(Crop crop) {
        return cropDAO.addCrop(crop);
    }

    public List<Crop> getAllCrops() {
        return cropDAO.getAllCrops();
    }
    
    public Crop getCropById(int id) {
        return cropDAO.getCropById(id);
    }

    public void updateCrop(Crop crop) { cropDAO.updateCrop(crop); }

    public void deleteCrop(int id) { cropDAO.deleteCrop(id); }

}

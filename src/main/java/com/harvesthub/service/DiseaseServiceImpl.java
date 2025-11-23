
package com.harvesthub.service;

import com.harvesthub.dao.DiseaseDAO;
import com.harvesthub.dao.DiseaseDAOImpl;
import com.harvesthub.model.Disease;
import com.harvesthub.service.DiseaseService;
import com.harvesthub.util.DiseaseUtil;

import jakarta.servlet.ServletContext;

public class DiseaseServiceImpl implements DiseaseService {

    private final DiseaseDAO diseaseDAO = new DiseaseDAOImpl();

    @Override
    public String detectDisease(ServletContext context, String crop, String symptoms, String city) throws Exception {
        return DiseaseUtil.getDiseasePrediction(context, crop, symptoms, city);
    }

    @Override
    public boolean saveDiseaseResult(Disease disease) {
        return diseaseDAO.saveDisease(disease);
    }
}

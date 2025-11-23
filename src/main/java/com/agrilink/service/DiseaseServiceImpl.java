/*package com.agrilink.service;

import com.agrilink.service.DiseaseService;
import com.agrilink.util.DiseaseUtil;

import jakarta.servlet.ServletContext;

public class DiseaseServiceImpl implements DiseaseService {
    @Override
    public String detectDisease(ServletContext context, String crop, String symptoms, String city) throws Exception {
        return DiseaseUtil.getDiseasePrediction(context, crop, symptoms, city);
    }
}*/


// DiseaseServiceImpl.java
package com.agrilink.service;

import com.agrilink.dao.DiseaseDAO;
import com.agrilink.dao.DiseaseDAOImpl;
import com.agrilink.model.Disease;
import com.agrilink.service.DiseaseService;
import com.agrilink.util.DiseaseUtil;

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

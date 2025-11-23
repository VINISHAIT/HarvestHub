
package com.harvesthub.service;

import com.harvesthub.model.Disease;

import jakarta.servlet.ServletContext;

public interface DiseaseService {
    String detectDisease(ServletContext context, String crop, String symptoms, String city) throws Exception;
    boolean saveDiseaseResult(Disease disease);
}
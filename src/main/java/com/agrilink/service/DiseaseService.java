/*package com.agrilink.service;

import jakarta.servlet.ServletContext;

public interface DiseaseService {
    String detectDisease(ServletContext context, String crop, String symptoms, String city) throws Exception;
}*/

// DiseaseService.java
package com.agrilink.service;

import com.agrilink.model.Disease;
import jakarta.servlet.ServletContext;

public interface DiseaseService {
    String detectDisease(ServletContext context, String crop, String symptoms, String city) throws Exception;
    boolean saveDiseaseResult(Disease disease);
}
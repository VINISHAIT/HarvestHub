// DiseaseDAO.java
package com.agrilink.dao;

import com.agrilink.model.Disease;
import java.util.List;

public interface DiseaseDAO {
    boolean saveDisease(Disease disease);
    List<Disease> getRecentDiseases(int limit);
}
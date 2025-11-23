
package com.harvesthub.dao;

import java.util.List;

import com.harvesthub.model.Disease;

public interface DiseaseDAO {
    boolean saveDisease(Disease disease);
    List<Disease> getRecentDiseases(int limit);
}
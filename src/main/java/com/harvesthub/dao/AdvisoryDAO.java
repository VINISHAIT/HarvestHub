
package com.harvesthub.dao;

import java.util.List;

import com.harvesthub.model.Advisory;

public interface AdvisoryDAO {
    boolean saveAdvisory(Advisory advisory);
    List<Advisory> getAllAdvisories();
    List<Advisory> getAdvisoryByCrop(String cropName);
}

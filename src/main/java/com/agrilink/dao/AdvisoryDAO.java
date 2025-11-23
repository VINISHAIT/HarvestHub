/*package com.agrilink.dao;

import com.agrilink.model.Advisory;
import java.util.List;

public interface AdvisoryDAO {
    List<Advisory> getAllAdvisories();
    List<Advisory> getAdvisoryByCrop(String crop);
}*/

// AdvisoryDAO.java
package com.agrilink.dao;

import com.agrilink.model.Advisory;
import java.util.List;

public interface AdvisoryDAO {
    boolean saveAdvisory(Advisory advisory);
    List<Advisory> getAllAdvisories();
    List<Advisory> getAdvisoryByCrop(String cropName);
}

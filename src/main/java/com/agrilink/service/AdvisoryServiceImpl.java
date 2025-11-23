/*package com.agrilink.service;

import com.agrilink.service.AdvisoryService;
import com.agrilink.util.AdvisoryUtil;
import jakarta.servlet.ServletContext;

public class AdvisoryServiceImpl implements AdvisoryService {

    // Simple method—calls Gemini and returns advisory text
    @Override
    public String getRealTimeAdvisory(ServletContext context, String crop, String city, String extraContext) throws Exception {
        return AdvisoryUtil.getAdvisoryFromGemini(context, crop, city, extraContext);
    }
}*/

// AdvisoryServiceImpl.java
package com.agrilink.service;

import com.agrilink.dao.AdvisoryDAO;
import com.agrilink.dao.AdvisoryDAOImpl;
import com.agrilink.model.Advisory;
import com.agrilink.service.AdvisoryService;
import com.agrilink.util.AdvisoryUtil;

import jakarta.servlet.ServletContext;

public class AdvisoryServiceImpl implements AdvisoryService {

    private final AdvisoryDAO advisoryDAO = new AdvisoryDAOImpl();

    @Override
    public String getRealTimeAdvisory(ServletContext context, String crop, String city, String extraContext) throws Exception {
        return AdvisoryUtil.getAdvisoryFromGemini(context, crop, city, extraContext);
    }

    @Override
    public boolean saveAdvisory(Advisory advisory) {
        return advisoryDAO.saveAdvisory(advisory);
    }
}


package com.harvesthub.service;

import com.harvesthub.dao.AdvisoryDAO;
import com.harvesthub.dao.AdvisoryDAOImpl;
import com.harvesthub.model.Advisory;
import com.harvesthub.service.AdvisoryService;
import com.harvesthub.util.AdvisoryUtil;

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

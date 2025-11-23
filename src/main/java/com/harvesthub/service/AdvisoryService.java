
package com.harvesthub.service;

import com.harvesthub.model.Advisory;

import jakarta.servlet.ServletContext;

public interface AdvisoryService {
    String getRealTimeAdvisory(ServletContext context, String crop, String city, String extraContext) throws Exception;
    boolean saveAdvisory(Advisory advisory);
}

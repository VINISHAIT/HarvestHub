/*package com.agrilink.service;

import com.agrilink.model.Advisory;

import jakarta.servlet.ServletContext;
import java.util.List;

public interface AdvisoryService {

	String getRealTimeAdvisory(ServletContext servletContext, String trim, String city, String extra) throws Exception;
}*/


// AdvisoryService.java
package com.agrilink.service;

import com.agrilink.model.Advisory;
import jakarta.servlet.ServletContext;

public interface AdvisoryService {
    String getRealTimeAdvisory(ServletContext context, String crop, String city, String extraContext) throws Exception;
    boolean saveAdvisory(Advisory advisory);
}

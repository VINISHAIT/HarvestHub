/*package com.agrilink.controller;

import com.agrilink.util.AdvisoryUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletContext;

import java.io.IOException;

@WebServlet("/advisory")
public class AdvisoryController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String crop = req.getParameter("crop");
        String city = req.getParameter("city");
        String extra = req.getParameter("extra");

        ServletContext ctx = getServletContext();

        try {
            String result = AdvisoryUtil.getAdvisoryFromGemini(ctx, crop, city, extra);

            // 🔥 Debug print — extremely important
            System.out.println("FINAL ADVISORY RESPONSE: " + result);

            req.setAttribute("advisoryText", result);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Failed to fetch advisory: " + e.getMessage());
        }

        req.getRequestDispatcher("jsp/advisory.jsp").forward(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("jsp/advisory.jsp").forward(req, resp);
    }
}*/

package com.agrilink.controller;

import com.agrilink.model.Advisory;
import com.agrilink.service.AdvisoryService;
import com.agrilink.service.AdvisoryServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletContext;

import java.io.IOException;

@WebServlet("/advisory")
public class AdvisoryController extends HttpServlet {

    private final AdvisoryService advisoryService = new AdvisoryServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String crop = req.getParameter("crop");
        String city = req.getParameter("city");
        String extra = req.getParameter("extra");

        ServletContext ctx = getServletContext();

        try {
            String result = advisoryService.getRealTimeAdvisory(ctx, crop, city, extra);
 
            // Remove '**' from the result
            if (result != null) {
                result = result.replace("**", "");
            }

            // Save to DB
            Advisory advisory = new Advisory();
            advisory.setCrop(crop);
            advisory.setAdvisoryText(result);
            advisoryService.saveAdvisory(advisory);

            req.setAttribute("advisoryText", result);
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Failed to fetch advisory: " + e.getMessage());
        }

        req.getRequestDispatcher("jsp/advisory.jsp").forward(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("jsp/advisory.jsp").forward(req, resp);
    }
}

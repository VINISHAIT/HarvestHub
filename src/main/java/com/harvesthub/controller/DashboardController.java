
package com.harvesthub.controller;

import com.harvesthub.dao.AdvisoryDAOImpl;
import com.harvesthub.dao.DiseaseDAOImpl;
import com.harvesthub.model.Advisory;
import com.harvesthub.model.Crop;
import com.harvesthub.model.Disease;
import com.harvesthub.service.CropService;
import com.harvesthub.service.CropServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/addCrop")
public class DashboardController extends HttpServlet {

    private final CropService cropService = new CropServiceImpl();
    private final AdvisoryDAOImpl advisoryDAO = new AdvisoryDAOImpl();
    private final DiseaseDAOImpl diseaseDAO = new DiseaseDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int farmerId = Integer.parseInt(request.getParameter("farmerId"));
        String cropName = request.getParameter("cropName");
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        double price = Double.parseDouble(request.getParameter("price"));
        String imagePath = request.getParameter("imagePath"); // from file upload

        Crop crop = new Crop();
        crop.setFarmerId(farmerId);
        crop.setCropName(cropName);
        crop.setQuantity(quantity);
        crop.setPrice(price);
        crop.setImagePath(imagePath);

        cropService.addCrop(crop);

        response.sendRedirect("marketplace.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Fetch recent advisories and diseases for dashboard summary
        List<Advisory> recentAdvisories = advisoryDAO.getAllAdvisories(); // or limit to 5
        List<Disease> recentDiseases = diseaseDAO.getRecentDiseases(5);

        request.setAttribute("advisories", recentAdvisories);
        request.setAttribute("diseases", recentDiseases);

        request.getRequestDispatcher("jsp/dashboard.jsp").forward(request, response);
    }
}

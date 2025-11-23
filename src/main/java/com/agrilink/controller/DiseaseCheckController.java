/*package com.agrilink.controller;

import com.agrilink.service.DiseaseService;
import com.agrilink.service.DiseaseServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/diseaseCheck")
public class DiseaseCheckController extends HttpServlet {

    private final DiseaseService diseaseService = new DiseaseServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String crop = req.getParameter("crop");
        String symptoms = req.getParameter("symptoms");
        String city = req.getParameter("city");

        try {
            String result = diseaseService.detectDisease(getServletContext(), crop, symptoms, city);
            req.setAttribute("diseaseResult", result);
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Disease detection failed: " + e.getMessage());
        }

        req.getRequestDispatcher("jsp/disease-result.jsp").forward(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("jsp/symptom-check.jsp").forward(req, resp);
    }
}*/


package com.agrilink.controller;

import com.agrilink.model.Disease;
import com.agrilink.service.DiseaseService;
import com.agrilink.service.DiseaseServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/diseaseCheck")
public class DiseaseCheckController extends HttpServlet {

    private final DiseaseService diseaseService = new DiseaseServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String crop = req.getParameter("crop");
        String symptoms = req.getParameter("symptoms");
        String city = req.getParameter("city");

        try {
            String result = diseaseService.detectDisease(getServletContext(), crop, symptoms, city);
            // Remove '**' from the result
            if (result != null) {
                result = result.replace("**", "");
            }

            req.setAttribute("diseaseResult", result);

            // Save to DB
            Disease disease = new Disease();
            disease.setCrop(crop);
            disease.setCity(city);
            disease.setSymptoms(symptoms);
            disease.setDiagnosis(result);
            disease.setDetectedAt(java.time.LocalDateTime.now());

            diseaseService.saveDiseaseResult(disease);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Disease detection failed: " + e.getMessage());
        }

        req.getRequestDispatcher("jsp/disease-result.jsp").forward(req, resp);
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("jsp/symptom-check.jsp").forward(req, resp);
    }
}

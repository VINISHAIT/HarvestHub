package com.harvesthub.controller;

import com.harvesthub.model.Weather;
import com.harvesthub.service.WeatherService;
import com.harvesthub.service.WeatherServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/weather")
public class WeatherController extends HttpServlet {

    private final WeatherService weatherService = new WeatherServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Show weather form (forward to JSP)
        req.getRequestDispatcher("/jsp/weather.jsp").forward(req, resp);
    }

    // Accept form submit or AJAX as POST
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String city = req.getParameter("city");
        if (city == null || city.isBlank()) {
            req.setAttribute("error", "Please enter a city name.");
            req.getRequestDispatcher("/jsp/weather.jsp").forward(req, resp);
            return;
        }

        try {
            Weather info = weatherService.getCurrentWeather(getServletContext(), city.trim());
            req.setAttribute("weather", info);
        } catch (Exception e) {
            req.setAttribute("error", "Failed to fetch weather: " + e.getMessage());
        }

        req.getRequestDispatcher("/jsp/weather.jsp").forward(req, resp);
    }
}

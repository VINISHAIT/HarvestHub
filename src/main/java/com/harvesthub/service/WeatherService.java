package com.harvesthub.service;

import com.harvesthub.model.Weather;

import jakarta.servlet.ServletContext;

public interface WeatherService {
    Weather getCurrentWeather(ServletContext context, String city) throws Exception;
}

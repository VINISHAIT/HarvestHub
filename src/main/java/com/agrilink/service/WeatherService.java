package com.agrilink.service;

import com.agrilink.model.Weather;
import jakarta.servlet.ServletContext;

public interface WeatherService {
    Weather getCurrentWeather(ServletContext context, String city) throws Exception;
}

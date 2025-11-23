package com.agrilink.service;

import com.agrilink.model.Weather;
import com.agrilink.service.WeatherService;
import com.agrilink.util.WeatherAPIUtil;

import jakarta.servlet.ServletContext;

public class WeatherServiceImpl implements WeatherService {

    @Override
    public Weather getCurrentWeather(ServletContext context, String city) throws Exception {
        return WeatherAPIUtil.fetchCurrentWeather(context, city);
    }
}

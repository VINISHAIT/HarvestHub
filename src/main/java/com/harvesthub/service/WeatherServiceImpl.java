package com.harvesthub.service;

import com.harvesthub.model.Weather;
import com.harvesthub.service.WeatherService;
import com.harvesthub.util.WeatherAPIUtil;

import jakarta.servlet.ServletContext;

public class WeatherServiceImpl implements WeatherService {

    @Override
    public Weather getCurrentWeather(ServletContext context, String city) throws Exception {
        return WeatherAPIUtil.fetchCurrentWeather(context, city);
    }
}

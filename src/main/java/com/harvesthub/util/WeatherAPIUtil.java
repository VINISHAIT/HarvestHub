package com.harvesthub.util;

import org.json.JSONArray;
import org.json.JSONObject;

import com.harvesthub.model.Weather;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import jakarta.servlet.ServletContext;

public class WeatherAPIUtil {

    // Build URL and call OpenWeatherMap current weather API (metric units)
    public static Weather fetchCurrentWeather(ServletContext context, String city) throws Exception {
        String apiKey = context.getInitParameter("OPENWEATHER_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("OPENWEATHER_API_KEY is not configured in web.xml");
        }

        // encode city for URL (basic)
        String q = java.net.URLEncoder.encode(city, "UTF-8");
        String endpoint = String.format(
            "https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric",
            q, apiKey
        );

        URL url = new URL(endpoint);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.setConnectTimeout(8000);
        con.setReadTimeout(8000);

        int status = con.getResponseCode();
        BufferedReader in;
        if (status >= 200 && status < 300) {
            in = new BufferedReader(new InputStreamReader(con.getInputStream()));
        } else {
            in = new BufferedReader(new InputStreamReader(con.getErrorStream()));
        }
        StringBuilder content = new StringBuilder();
        String line;
        while ((line = in.readLine()) != null) {
            content.append(line);
        }
        in.close();
        con.disconnect();

        String jsonString = content.toString();

        if (status < 200 || status >= 300) {
            // try to surface error message
            String message = "Weather API error: HTTP " + status;
            try {
                JSONObject err = new JSONObject(jsonString);
                if (err.has("message")) message += " - " + err.getString("message");
            } catch (Exception ignored) {}
            throw new RuntimeException(message);
        }

        JSONObject root = new JSONObject(jsonString);
        Weather info = new Weather();
        info.setRawJson(jsonString);

        info.setCity(root.optString("name", city));
        JSONObject sys = root.optJSONObject("sys");
        if (sys != null) info.setCountry(sys.optString("country", ""));

        JSONObject coord = root.optJSONObject("coord");
        if (coord != null) {
            info.setLon(coord.optDouble("lon", 0.0));
            info.setLat(coord.optDouble("lat", 0.0));
        }

        JSONObject main = root.optJSONObject("main");
        if (main != null) {
            info.setTemperatureC(main.optDouble("temp", Double.NaN));
            info.setHumidity(main.optInt("humidity", -1));
        }

        JSONObject wind = root.optJSONObject("wind");
        if (wind != null) {
            info.setWindSpeed(wind.optDouble("speed", 0.0));
        }

        JSONArray weatherArr = root.optJSONArray("weather");
        if (weatherArr != null && weatherArr.length() > 0) {
            JSONObject w0 = weatherArr.getJSONObject(0);
            info.setDescription(w0.optString("description", ""));
        }

        return info;
    }
}

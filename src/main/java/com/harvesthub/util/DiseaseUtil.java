package com.harvesthub.util;

import jakarta.servlet.ServletContext;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class DiseaseUtil {

	private static final String MODEL = "gemini-2.0-flash"; 
    private static final String ENDPOINT_FMT = "https://generativelanguage.googleapis.com/v1beta/models/%s:generateContent";

    public static String getDiseasePrediction(ServletContext ctx, String crop, String symptoms, String city) throws Exception {
        String apiKey = ctx.getInitParameter("GEMINI_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("GEMINI_API_KEY not configured");
        }

        String prompt = buildPrompt(crop, symptoms, city);
        String endpoint = String.format(ENDPOINT_FMT, MODEL);

        HttpURLConnection con = (HttpURLConnection) new URL(endpoint).openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("x-goog-api-key", apiKey);
        con.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        con.setDoOutput(true);

        JSONObject part = new JSONObject().put("text", prompt);
        JSONObject content = new JSONObject().put("parts", new JSONArray().put(part));
        JSONObject body = new JSONObject().put("contents", new JSONArray().put(content));

        JSONObject config = new JSONObject();
        config.put("temperature", 0.4);
        config.put("topP", 0.9);
        config.put("maxOutputTokens", 500);
        body.put("generationConfig", config);

        byte[] out = body.toString().getBytes(StandardCharsets.UTF_8);
        con.setFixedLengthStreamingMode(out.length);
        try (OutputStream os = con.getOutputStream()) {
            os.write(out);
        }

        int status = con.getResponseCode();
        InputStream is = (status >= 200 && status < 300) ? con.getInputStream() : con.getErrorStream();
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
        }

        if (status < 200 || status >= 300) {
            throw new IOException("Gemini API error: " + sb.toString());
        }

        JSONObject resp = new JSONObject(sb.toString());
        JSONArray candidates = resp.optJSONArray("candidates");
        if (candidates == null || candidates.length() == 0) return null;

        JSONObject contentObj = candidates.getJSONObject(0).optJSONObject("content");
        JSONArray parts = contentObj.optJSONArray("parts");
        return parts.getJSONObject(0).optString("text", "").trim();
    }

    private static String buildPrompt(String crop, String symptoms, String city) {
        return "You are a plant disease expert. Based on the following:\n"
                + "Crop: " + crop + "\n"
                + "Location: " + city + "\n"
                + "Symptoms: " + symptoms + "\n"
                + "Provide:\n"
                + "1. Likely disease name\n"
                + "2. Description\n"
                + "3. Immediate actions\n"
                + "4. Safe treatments\n"
                + "5. Preventive advice\n"
                + "Make it simple and farmer-friendly.";
    }
}
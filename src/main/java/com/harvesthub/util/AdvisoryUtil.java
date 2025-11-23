package com.harvesthub.util;

import jakarta.servlet.ServletContext;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class AdvisoryUtil {

    private static final String MODEL = "gemini-2.0-flash"; 
    private static final String ENDPOINT_FMT = "https://generativelanguage.googleapis.com/v1beta/models/%s:generateContent";

    public static String getAdvisoryFromGemini(ServletContext ctx, String crop, String city, String extraContext) throws Exception {

        String apiKey = ctx.getInitParameter("GEMINI_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("GEMINI_API_KEY is not configured in web.xml");
        }

        String prompt = buildPrompt(crop, city, extraContext);

        String endpoint = String.format(ENDPOINT_FMT, MODEL);
        URL url = new URL(endpoint);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();

        con.setRequestMethod("POST");
        con.setRequestProperty("x-goog-api-key", apiKey);
        con.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        con.setDoOutput(true);

        // Build request body
        JSONObject part = new JSONObject();
        part.put("text", prompt);

        JSONObject content = new JSONObject();
        content.put("parts", new JSONArray().put(part));

        JSONArray contents = new JSONArray();
        contents.put(content);

        JSONObject body = new JSONObject();
        body.put("contents", contents);

        // VALID way for Gemini configs
        JSONObject generationConfig = new JSONObject();
        generationConfig.put("temperature", 0.3);
        generationConfig.put("topP", 0.9);
        generationConfig.put("maxOutputTokens", 500);

        body.put("generationConfig", generationConfig);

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

        // DEBUG: print raw JSON from Gemini
        System.out.println("RAW GEMINI RESPONSE: " + sb.toString());

        if (status < 200 || status >= 300) {
            JSONObject err = new JSONObject(sb.toString());
            throw new IOException("Gemini API error: " + err.toString());
        }

        JSONObject resp = new JSONObject(sb.toString());

        // Extract output text
        if (!resp.has("candidates")) return null;
        JSONArray candidates = resp.getJSONArray("candidates");
        if (candidates.length() == 0) return null;

        JSONObject first = candidates.getJSONObject(0);
        JSONObject contentObj = first.optJSONObject("content");

        if (contentObj == null) return null;
        JSONArray parts = contentObj.optJSONArray("parts");

        if (parts == null || parts.length() == 0) return null;

        return parts.getJSONObject(0).optString("text", "").trim();
    }

    private static String buildPrompt(String crop, String city, String extra) {
        StringBuilder sb = new StringBuilder();
        sb.append("You are an expert agriculture advisor. Provide real and accurate crop advisory.\n");
        sb.append("Crop: ").append(crop).append(".\n");

        if (city != null && !city.isBlank()) {
            sb.append("Location: ").append(city).append(".\n");
        }

        sb.append("Provide clear sections:\n");
        sb.append("1. Summary\n");
        sb.append("2. Symptoms to watch\n");
        sb.append("3. Immediate actions\n");
        sb.append("4. Preventive measures\n");
        sb.append("5. Fertilizer / Foliar recommendations (safe only)\n");
        sb.append("6. Irrigation schedule\n\n");

        if (extra != null && !extra.isBlank()) {
            sb.append("Additional farmer observation: ").append(extra).append("\n");
        }

        sb.append("Make content simple, accurate, and safe.");
        return sb.toString();
    }
}

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.harvesthub.model.Weather" %>
<%
    Weather w = (Weather) request.getAttribute("weather");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Weather - AgriLink</title>
    <style>
        body { font-family: Arial, sans-serif; background:#f4fff4; margin:0; padding:20px;}
        .box { max-width:800px; margin:30px auto; background:white; padding:20px; border-radius:10px; box-shadow:0 4px 12px rgba(0,0,0,0.08);}
        form input[type="text"] { width:70%; padding:8px; font-size:16px; border-radius:6px; border:1px solid #ccc;}
        form button { padding:8px 12px; font-size:16px; border-radius:6px; background:#2e7d32; color:white; border:none; cursor:pointer; }
        .result { margin-top:20px; display:flex; gap:20px; align-items:center; }
        .metric { padding:10px; background:#f7fff7; border-radius:8px; min-width:150px; text-align:center; box-shadow:0 2px 6px rgba(0,0,0,0.04); }
        .error { color: #b00020; font-weight:600; }
       
    </style>
</head>
<body>

<body>
    <!-- Your page content -->

    <!-- Back Button -->
    <button onclick="goBack()" 
            style="background-color: #2e7d32; color: white; padding: 8px 15px; border-radius: 6px; border: none; cursor: pointer; font-weight: bold;">
        ← Back
    </button>

    <!-- Script for back functionality -->
    <script>
    function goBack() {
        if (document.referrer) { // checks if there is a previous page
            window.history.back();
        } else {
            window.location.href = '<%= request.getContextPath() %>/jsp/dashboard.jsp'; // fallback page
        }
    }
    </script>
</body>

<div class="box">
    <h2>Real-time Weather</h2>
    <form method="post" action="${pageContext.request.contextPath}/weather">
        <input type="text" name="city" placeholder="Enter city (e.g., Hyderabad,IN or Chennai)" required />
        <button type="submit">Get Weather</button>
    </form>

 <c:if test="${empty weather and empty error}">
    <p style="color:gray; margin-top:10px;">Enter a city to get real-time weather updates.</p>
</c:if>

<c:if test="${not empty error}">
    <p class="error">${error}</p>
</c:if>


    <%
        if (w != null) {
    %>
        <div class="result">
            <div>
                <h3><%= w.getCity() %> <small>(<%= w.getCountry() %>)</small></h3>
                <p><em><%= w.getDescription() != null ? w.getDescription() : "" %></em></p>
            </div>

            <div class="metric">
                <div><strong><%= String.format("%.1f", w.getTemperatureC()) %> °C</strong></div>
                <div>Temperature</div>
            </div>

            <div class="metric">
                <div><strong><%= w.getHumidity() %> %</strong></div>
                <div>Humidity</div>
            </div>

            <div class="metric">
                <div><strong><%= String.format("%.1f", w.getWindSpeed()) %> m/s</strong></div>
                <div>Wind</div>
            </div>

            <div class="metric">
                <div><strong>Lat: <%= w.getLat() %></strong></div>
                <div>Lon: <%= w.getLon() %></div>
            </div>
        </div>
    <%
        } else if (error != null) {
    %>
        <p class="error"><%= error %></p>
    <%
        }
    %>
</div>
</body>
</html>  
<%-- <%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Disease Result</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        .result-box { margin-top: 20px; padding: 15px; background: #f3f3f3; border-radius: 8px; border: 1px solid #ccc; white-space: pre-wrap; }
        .error { color: red; }
    </style>
</head>
<body>
<h2>Disease Detection Result</h2>
<%
    String result = (String) request.getAttribute("diseaseResult");
    String error = (String) request.getAttribute("error");
%>
<% if (result != null) { %>
    <div class="result-box"><%= result %></div>
<% } %>
<% if (error != null) { %>
    <div class="result-box error"><%= error %></div>
<% } %>
</body>
</html> --%>


<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Disease Detection Result</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: #f4f9f4;
            padding: 40px;
        }

        .container {
            width: 600px;
            margin: auto;
            background: #fff;
            border-radius: 15px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.15);
            padding: 25px;
        }

        h2 {
            background: linear-gradient(to right, #2e7d32, #4caf50);
            color: white;
            padding: 12px;
            border-radius: 10px;
            text-align: center;
            margin-bottom: 20px;
        }

        .box {
            padding: 18px;
            border-radius: 10px;
            font-size: 16px;
            white-space: pre-wrap;
            border-left: 5px solid #4caf50;
            background: #e8f5e9;
            color: #1b5e20;
        }

        .error-box {
            border-left: 5px solid #e53935;
            background: #ffebee;
            color: #b71c1c;
        }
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


<div class="container">

    <h2>🌿 Disease Detection Result</h2>

    <%
        String result = (String) request.getAttribute("diseaseResult");
        String error = (String) request.getAttribute("error");
    %>

    <% if (result != null) { %>
        <div class="box"><%= result %></div>
    <% } %>

    <% if (error != null) { %>
        <div class="box error-box"><%= error %></div>
    <% } %>

</div>

</body>
</html>

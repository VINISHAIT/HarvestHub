<%@ page contentType="text/html;charset=UTF-8" language="java" %>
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
</html>
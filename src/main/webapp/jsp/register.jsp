<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>AgriLink | Register</title>
    <style>
        body {
            margin: 0; font-family: "Poppins", sans-serif;
            background: linear-gradient(to right, #2e7d32, #66bb6a);
            height: 100vh; display: flex; justify-content: center; align-items: center;
        }
        .register-container {
            background: #fff; padding: 40px; border-radius: 20px;
            box-shadow: 0 5px 20px rgba(0,0,0,0.2); width: 350px; text-align: center;
        }
        h1 { margin-bottom: 25px; color: #2e7d32; }
        input, select {
            width: 90%; padding: 12px; margin: 8px 0; border: 1px solid #ccc;
            border-radius: 8px; font-size: 14px;
        }
        button {
            width: 95%; background-color: #2e7d32; border: none; color: white;
            padding: 12px; border-radius: 8px; font-size: 16px; cursor: pointer; margin-top: 15px;
        }
        button:hover { background-color: #1b5e20; }
        .error { color: red; font-size: 14px; margin-top: 10px; }
        
      
    </style>
</head>
<body>


<div class="register-container">
    <h1>Register</h1>
    <form action="${pageContext.request.contextPath}/register" method="post">
        <input type="text" name="name" placeholder="Enter your name" required><br>
        <input type="email" name="email" placeholder="Enter your email" required><br>
        <input type="password" name="password" placeholder="Enter your password" required><br>
        <select name="role" required>
            <option value="">Select role</option>
            <option value="farmer">Farmer</option>
            <option value="admin">Admin</option>
        </select><br>
        <button type="submit">Register</button>
    </form>
    
    <p style="margin-top: 15px; font-size: 14px; color: #2e7d32;">
    Already have an account? 
    <a href="${pageContext.request.contextPath}/login" style="color: #ffcc00; text-decoration: none; font-weight: bold;">
        Login
    </a>
</p>
    
    <%
        String error = (String) request.getAttribute("error");
        if(error != null) {
    %>
        <div class="error"><%= error %></div>
    <% } %>
</div>
</body>
</html>
